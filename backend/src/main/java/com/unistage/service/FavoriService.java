package com.unistage.service;

import com.unistage.dto.OffreStageResponseDTO;
import com.unistage.entity.Etudiant;
import com.unistage.entity.Favori;
import com.unistage.entity.OffreStage;
import com.unistage.exception.BadRequestException;
import com.unistage.exception.ResourceNotFoundException;
import com.unistage.repository.EtudiantRepository;
import com.unistage.repository.FavoriRepository;
import com.unistage.repository.OffreStageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FavoriService {

    private final FavoriRepository favoriRepository;
    private final EtudiantRepository etudiantRepository;
    private final OffreStageRepository offreStageRepository;

    public FavoriService(FavoriRepository favoriRepository, EtudiantRepository etudiantRepository, OffreStageRepository offreStageRepository) {
        this.favoriRepository = favoriRepository;
        this.etudiantRepository = etudiantRepository;
        this.offreStageRepository = offreStageRepository;
    }

    @Transactional
    public void ajouterFavori(Long offreId, String userEmail) {
        Etudiant etudiant = etudiantRepository.findByUtilisateurEmail(userEmail)
                .orElseThrow(() -> new BadRequestException("Seuls les étudiants peuvent ajouter des offres en favoris"));

        OffreStage offreStage = offreStageRepository.findById(offreId)
                .orElseThrow(() -> new ResourceNotFoundException("OffreStage", "id", offreId));

        if (!favoriRepository.existsByEtudiantAndOffreStage(etudiant, offreStage)) {
            Favori favori = Favori.builder()
                    .etudiant(etudiant)
                    .offreStage(offreStage)
                    .dateAjout(LocalDateTime.now())
                    .build();
            favoriRepository.save(favori);
        }
    }

    @Transactional
    public void supprimerFavori(Long offreId, String userEmail) {
        Etudiant etudiant = etudiantRepository.findByUtilisateurEmail(userEmail)
                .orElseThrow(() -> new BadRequestException("Étudiant non trouvé"));

        OffreStage offreStage = offreStageRepository.findById(offreId)
                .orElseThrow(() -> new ResourceNotFoundException("OffreStage", "id", offreId));

        favoriRepository.deleteByEtudiantAndOffreStage(etudiant, offreStage);
    }

    public List<OffreStageResponseDTO> getMesFavoris(String userEmail) {
        return favoriRepository.findByEtudiantUtilisateurEmail(userEmail).stream()
                .map(f -> mapToOffreDTO(f.getOffreStage()))
                .collect(Collectors.toList());
    }

    public List<Long> getMesFavorisIds(String userEmail) {
        return favoriRepository.findByEtudiantUtilisateurEmail(userEmail).stream()
                .map(f -> f.getOffreStage().getId())
                .collect(Collectors.toList());
    }

    private OffreStageResponseDTO mapToOffreDTO(OffreStage offre) {
        var entreprise = offre.getEntreprise();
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
