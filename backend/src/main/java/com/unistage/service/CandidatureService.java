package com.unistage.service;

import com.unistage.dto.CandidatureRequestDTO;
import com.unistage.dto.CandidatureResponseDTO;
import com.unistage.entity.*;
import com.unistage.exception.BadRequestException;
import com.unistage.exception.ResourceNotFoundException;
import com.unistage.repository.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CandidatureService {

    private final CandidatureRepository candidatureRepository;
    private final OffreStageRepository offreStageRepository;
    private final EtudiantRepository etudiantRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final NotificationService notificationService;

    public CandidatureService(CandidatureRepository candidatureRepository,
                              OffreStageRepository offreStageRepository,
                              EtudiantRepository etudiantRepository,
                              UtilisateurRepository utilisateurRepository,
                              NotificationService notificationService) {
        this.candidatureRepository = candidatureRepository;
        this.offreStageRepository = offreStageRepository;
        this.etudiantRepository = etudiantRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.notificationService = notificationService;
    }

    @Transactional
    public CandidatureResponseDTO postuler(CandidatureRequestDTO request, String userEmail) {
        Etudiant etudiant = etudiantRepository.findByUtilisateurEmail(userEmail)
                .orElseThrow(() -> new BadRequestException("Seuls les étudiants enregistrés peuvent déposer des candidatures"));

        OffreStage offreStage = offreStageRepository.findById(request.getOffreStageId())
                .orElseThrow(() -> new ResourceNotFoundException("OffreStage", "id", request.getOffreStageId()));

        if (offreStage.getStatut() != StatutOffre.OUVERTE) {
            throw new BadRequestException("Cette offre de stage n'est plus ouverte aux candidatures");
        }

        // Validation P10 : Vérification obligatoire du CV
        if (etudiant.getCv() == null || etudiant.getCv().trim().isEmpty()) {
            throw new BadRequestException("Vous devez d'abord ajouter un CV à votre profil pour postuler.");
        }

        // Validation P10 : Vérification obligatoire de la Lettre de Motivation
        if (request.getLettreMotivation() == null || request.getLettreMotivation().trim().isEmpty()) {
            throw new BadRequestException("Vous devez rédiger une lettre de motivation pour postuler.");
        }

        if (candidatureRepository.existsByEtudiantAndOffreStage(etudiant, offreStage)) {
            throw new BadRequestException("Vous avez déjà postulé à cette offre de stage");
        }

        Candidature candidature = Candidature.builder()
                .dateSoumission(LocalDateTime.now())
                .lettreMotivation(request.getLettreMotivation())
                .statut(StatutCandidature.EN_ATTENTE)
                .etudiant(etudiant)
                .offreStage(offreStage)
                .build();

        Candidature saved = candidatureRepository.save(candidature);

        // Notification in-app pour l'entreprise partenaire
        if (offreStage.getEntreprise() != null && offreStage.getEntreprise().getUtilisateur() != null) {
            notificationService.creerNotification(
                offreStage.getEntreprise().getUtilisateur(),
                "Nouvelle candidature reçue de " + etudiant.getUtilisateur().getPrenom() + " " + etudiant.getUtilisateur().getNom() + " pour l'offre : " + offreStage.getTitre(),
                "/entreprise/offres/" + offreStage.getId() + "/candidatures"
            );
        }

        return mapToResponseDTO(saved);
    }

    public List<CandidatureResponseDTO> getMesCandidatures(String userEmail) {
        return candidatureRepository.findByEtudiantUtilisateurEmail(userEmail).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<CandidatureResponseDTO> getCandidaturesEntreprise(String userEmail) {
        return candidatureRepository.findByOffreStageEntrepriseUtilisateurEmail(userEmail).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<CandidatureResponseDTO> getCandidaturesParOffre(Long offreId, String userEmail) {
        OffreStage offreStage = offreStageRepository.findById(offreId)
                .orElseThrow(() -> new ResourceNotFoundException("OffreStage", "id", offreId));

        Utilisateur utilisateur = utilisateurRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé"));

        // Contrôle strict de propriété : 403 si l'entreprise n'est pas le propriétaire de l'offre
        if (utilisateur.getRole() != Role.ADMIN &&
            !offreStage.getEntreprise().getUtilisateur().getEmail().equals(userEmail)) {
            throw new AccessDeniedException("Accès refusé : vous n'êtes pas le propriétaire de cette offre");
        }

        return candidatureRepository.findByOffreStage(offreStage).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CandidatureResponseDTO updateStatutCandidature(Long candidatureId, StatutCandidature statut, String userEmail) {
        Candidature candidature = candidatureRepository.findById(candidatureId)
                .orElseThrow(() -> new ResourceNotFoundException("Candidature", "id", candidatureId));

        Utilisateur utilisateur = utilisateurRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé"));

        // Contrôle strict de propriété : 403 si l'entreprise ne possède pas l'offre associée
        if (utilisateur.getRole() != Role.ADMIN &&
            !candidature.getOffreStage().getEntreprise().getUtilisateur().getEmail().equals(userEmail)) {
            throw new AccessDeniedException("Accès refusé : vous n'êtes pas autorisé à modifier cette candidature");
        }

        candidature.setStatut(statut);
        Candidature updated = candidatureRepository.save(candidature);

        // Notification in-app pour l'étudiant concerné
        if (candidature.getEtudiant() != null && candidature.getEtudiant().getUtilisateur() != null) {
            String statutLabel = statut == StatutCandidature.ACCEPTEE ? "Acceptée 🎉" : "Non retenue ❌";
            notificationService.creerNotification(
                candidature.getEtudiant().getUtilisateur(),
                "Le statut de votre candidature pour l'offre \"" + candidature.getOffreStage().getTitre() + "\" est passé à : " + statutLabel,
                "/etudiant/mes-candidatures"
            );
        }

        return mapToResponseDTO(updated);
    }

    private CandidatureResponseDTO mapToResponseDTO(Candidature candidature) {
        Etudiant etudiant = candidature.getEtudiant();
        Utilisateur userEtudiant = etudiant != null ? etudiant.getUtilisateur() : null;
        OffreStage offre = candidature.getOffreStage();
        Entreprise entreprise = offre != null ? offre.getEntreprise() : null;

        return CandidatureResponseDTO.builder()
                .id(candidature.getId())
                .dateSoumission(candidature.getDateSoumission())
                .lettreMotivation(candidature.getLettreMotivation())
                .statut(candidature.getStatut())
                .etudiantId(etudiant != null ? etudiant.getId() : null)
                .nomEtudiant(userEtudiant != null ? userEtudiant.getNom() : null)
                .prenomEtudiant(userEtudiant != null ? userEtudiant.getPrenom() : null)
                .emailEtudiant(userEtudiant != null ? userEtudiant.getEmail() : null)
                .matriculeEtudiant(etudiant != null ? etudiant.getMatricule() : null)
                .ineEtudiant(etudiant != null ? etudiant.getIne() : null)
                .filiereEtudiant(etudiant != null ? etudiant.getFiliere() : null)
                .niveauEtudiant(etudiant != null ? etudiant.getNiveau() : null)
                .telephoneEtudiant(etudiant != null ? etudiant.getTelephone() : null)
                .cvEtudiant(etudiant != null ? etudiant.getCv() : null)
                .offreStageId(offre != null ? offre.getId() : null)
                .titreOffre(offre != null ? offre.getTitre() : null)
                .lieuOffre(offre != null ? offre.getLieu() : null)
                .entrepriseId(entreprise != null ? entreprise.getId() : null)
                .raisonSocialeEntreprise(entreprise != null ? entreprise.getRaisonSociale() : null)
                .build();
    }
}
