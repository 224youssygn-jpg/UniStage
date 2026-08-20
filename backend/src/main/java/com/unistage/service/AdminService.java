package com.unistage.service;

import com.unistage.dto.EntrepriseResponseDTO;
import com.unistage.dto.OffreStageResponseDTO;
import com.unistage.dto.StatistiquesDTO;
import com.unistage.entity.*;
import com.unistage.exception.ResourceNotFoundException;
import com.unistage.repository.CandidatureRepository;
import com.unistage.repository.EntrepriseRepository;
import com.unistage.repository.OffreStageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final EntrepriseRepository entrepriseRepository;
    private final OffreStageRepository offreStageRepository;
    private final CandidatureRepository candidatureRepository;

    public AdminService(EntrepriseRepository entrepriseRepository,
                        OffreStageRepository offreStageRepository,
                        CandidatureRepository candidatureRepository) {
        this.entrepriseRepository = entrepriseRepository;
        this.offreStageRepository = offreStageRepository;
        this.candidatureRepository = candidatureRepository;
    }

    public StatistiquesDTO getStatistiques() {
        List<Entreprise> entreprises = entrepriseRepository.findAll();
        List<OffreStage> offres = offreStageRepository.findAll();
        List<Candidature> candidatures = candidatureRepository.findAll();

        long totalEntreprises = entreprises.size();
        long entreprisesValidees = entreprises.stream().filter(e -> e.getStatutValidation() == StatutValidation.VALIDE).count();
        long entreprisesEnAttente = entreprises.stream().filter(e -> e.getStatutValidation() == StatutValidation.EN_ATTENTE).count();
        long entreprisesRejetees = entreprises.stream().filter(e -> e.getStatutValidation() == StatutValidation.REJETE).count();

        long totalOffres = offres.size();
        long offresOuvertes = offres.stream().filter(o -> o.getStatut() == StatutOffre.OUVERTE).count();
        long offresFermees = offres.stream().filter(o -> o.getStatut() == StatutOffre.FERMEE).count();

        long totalCandidatures = candidatures.size();
        long candidaturesEnAttente = candidatures.stream().filter(c -> c.getStatut() == StatutCandidature.EN_ATTENTE).count();
        long candidaturesAcceptees = candidatures.stream().filter(c -> c.getStatut() == StatutCandidature.ACCEPTEE).count();
        long candidaturesRejetees = candidatures.stream().filter(c -> c.getStatut() == StatutCandidature.REJETEE).count();

        return StatistiquesDTO.builder()
                .totalEntreprises(totalEntreprises)
                .entreprisesValidees(entreprisesValidees)
                .entreprisesEnAttente(entreprisesEnAttente)
                .entreprisesRejetees(entreprisesRejetees)
                .totalOffres(totalOffres)
                .offresOuvertes(offresOuvertes)
                .offresFermees(offresFermees)
                .totalCandidatures(totalCandidatures)
                .candidaturesEnAttente(candidaturesEnAttente)
                .candidaturesAcceptees(candidaturesAcceptees)
                .candidaturesRejetees(candidaturesRejetees)
                .build();
    }

    public List<EntrepriseResponseDTO> getAllEntreprises() {
        return entrepriseRepository.findAll().stream()
                .map(this::mapToEntrepriseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public EntrepriseResponseDTO validerEntreprise(Long id, StatutValidation nouveauStatut) {
        Entreprise entreprise = entrepriseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise", "id", id));

        entreprise.setStatutValidation(nouveauStatut);
        Entreprise updated = entrepriseRepository.save(entreprise);
        return mapToEntrepriseDTO(updated);
    }

    public List<OffreStageResponseDTO> getAllOffresSupervision() {
        return offreStageRepository.findAll().stream()
                .map(this::mapToOffreDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void supprimerOffre(Long id) {
        OffreStage offreStage = offreStageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OffreStage", "id", id));
        offreStageRepository.delete(offreStage);
    }

    private EntrepriseResponseDTO mapToEntrepriseDTO(Entreprise entreprise) {
        Utilisateur user = entreprise.getUtilisateur();
        return EntrepriseResponseDTO.builder()
                .id(entreprise.getId())
                .raisonSociale(entreprise.getRaisonSociale())
                .secteurActivite(entreprise.getSecteurActivite())
                .adresse(entreprise.getAdresse())
                .siteWeb(entreprise.getSiteWeb())
                .statutValidation(entreprise.getStatutValidation())
                .utilisateurId(user != null ? user.getId() : null)
                .nomContact(user != null ? user.getNom() : null)
                .prenomContact(user != null ? user.getPrenom() : null)
                .emailContact(user != null ? user.getEmail() : null)
                .build();
    }

    private OffreStageResponseDTO mapToOffreDTO(OffreStage offre) {
        Entreprise entreprise = offre.getEntreprise();
        return OffreStageResponseDTO.builder()
                .id(offre.getId())
                .titre(offre.getTitre())
                .description(offre.getDescription())
                .competencesRequises(offre.getCompetencesRequises())
                .dateDebut(offre.getDateDebut())
                .dateFin(offre.getDateFin())
                .lieu(offre.getLieu())
                .statut(offre.getStatut())
                .entrepriseId(entreprise != null ? entreprise.getId() : null)
                .raisonSociale(entreprise != null ? entreprise.getRaisonSociale() : null)
                .secteurActivite(entreprise != null ? entreprise.getSecteurActivite() : null)
                .adresseEntreprise(entreprise != null ? entreprise.getAdresse() : null)
                .siteWebEntreprise(entreprise != null ? entreprise.getSiteWeb() : null)
                .build();
    }
}
