package com.unistage.service;

import com.unistage.dto.OffreStageRequestDTO;
import com.unistage.dto.OffreStageResponseDTO;
import com.unistage.entity.Entreprise;
import com.unistage.entity.OffreStage;
import com.unistage.entity.Role;
import com.unistage.entity.StatutOffre;
import com.unistage.entity.Utilisateur;
import com.unistage.exception.BadRequestException;
import com.unistage.exception.ResourceNotFoundException;
import com.unistage.repository.EntrepriseRepository;
import com.unistage.repository.OffreStageRepository;
import com.unistage.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OffreStageService {

    private final OffreStageRepository offreStageRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final UtilisateurRepository utilisateurRepository;

    public OffreStageService(OffreStageRepository offreStageRepository,
                             EntrepriseRepository entrepriseRepository,
                             UtilisateurRepository utilisateurRepository) {
        this.offreStageRepository = offreStageRepository;
        this.entrepriseRepository = entrepriseRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    @Transactional
    public OffreStageResponseDTO createOffreStage(OffreStageRequestDTO request, String userEmail) {
        Entreprise entreprise = entrepriseRepository.findByUtilisateurEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise non trouvée pour l'utilisateur connecté"));

        // Règle de validation entreprise : Seule une entreprise avec statut VALIDE peut publier
        if (entreprise.getStatutValidation() != com.unistage.entity.StatutValidation.VALIDE) {
            throw new org.springframework.security.access.AccessDeniedException(
                "Votre compte entreprise n'a pas encore été validé par un administrateur."
            );
        }

        OffreStage offreStage = OffreStage.builder()
                .titre(request.getTitre())
                .description(request.getDescription())
                .competencesRequises(request.getCompetencesRequises())
                .dateDebut(request.getDateDebut())
                .dateFin(request.getDateFin())
                .lieu(request.getLieu())
                .statut(request.getStatut() != null ? request.getStatut() : StatutOffre.OUVERTE)
                .entreprise(entreprise)
                .build();

        OffreStage saved = offreStageRepository.save(offreStage);
        return mapToResponseDTO(saved);
    }

    public List<OffreStageResponseDTO> getAllOffresOuvertes() {
        return offreStageRepository.findByStatut(StatutOffre.OUVERTE).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<OffreStageResponseDTO> getMesOffresEntreprise(String userEmail) {
        Entreprise entreprise = entrepriseRepository.findByUtilisateurEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise non trouvée pour l'utilisateur connecté"));

        return offreStageRepository.findByEntreprise(entreprise).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<OffreStageResponseDTO> getAllOffres() {
        return offreStageRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public OffreStageResponseDTO getOffreById(Long id) {
        OffreStage offreStage = offreStageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OffreStage", "id", id));
        return mapToResponseDTO(offreStage);
    }

    @Transactional
    public OffreStageResponseDTO updateOffreStage(Long id, OffreStageRequestDTO request, String userEmail) {
        OffreStage offreStage = offreStageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OffreStage", "id", id));

        Utilisateur utilisateur = utilisateurRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé"));

        if (utilisateur.getRole() != Role.ADMIN && 
            !offreStage.getEntreprise().getUtilisateur().getEmail().equals(userEmail)) {
            throw new BadRequestException("Vous n'êtes pas autorisé à modifier cette offre");
        }

        offreStage.setTitre(request.getTitre());
        offreStage.setDescription(request.getDescription());
        offreStage.setCompetencesRequises(request.getCompetencesRequises());
        offreStage.setDateDebut(request.getDateDebut());
        offreStage.setDateFin(request.getDateFin());
        offreStage.setLieu(request.getLieu());
        if (request.getStatut() != null) {
            offreStage.setStatut(request.getStatut());
        }

        OffreStage updated = offreStageRepository.save(offreStage);
        return mapToResponseDTO(updated);
    }

    @Transactional
    public void deleteOffreStage(Long id, String userEmail) {
        OffreStage offreStage = offreStageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OffreStage", "id", id));

        Utilisateur utilisateur = utilisateurRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé"));

        if (utilisateur.getRole() != Role.ADMIN && 
            !offreStage.getEntreprise().getUtilisateur().getEmail().equals(userEmail)) {
            throw new BadRequestException("Vous n'êtes pas autorisé à supprimer cette offre");
        }

        offreStageRepository.delete(offreStage);
    }

    private OffreStageResponseDTO mapToResponseDTO(OffreStage offre) {
        Entreprise entreprise = offre.getEntreprise();
        String lieuStage = (offre.getLieu() != null && !offre.getLieu().trim().isEmpty()) 
                ? offre.getLieu() 
                : (entreprise != null && entreprise.getAdresse() != null ? entreprise.getAdresse() : "Labé");

        return OffreStageResponseDTO.builder()
                .id(offre.getId())
                .titre(offre.getTitre())
                .description(offre.getDescription())
                .competencesRequises(offre.getCompetencesRequises())
                .dateDebut(offre.getDateDebut())
                .dateFin(offre.getDateFin())
                .lieu(lieuStage)
                .statut(offre.getStatut())
                .entrepriseId(entreprise != null ? entreprise.getId() : null)
                .raisonSociale(entreprise != null ? entreprise.getRaisonSociale() : null)
                .secteurActivite(entreprise != null ? entreprise.getSecteurActivite() : null)
                .adresseEntreprise(entreprise != null ? entreprise.getAdresse() : null)
                .siteWebEntreprise(entreprise != null ? entreprise.getSiteWeb() : null)
                .build();
    }
}
