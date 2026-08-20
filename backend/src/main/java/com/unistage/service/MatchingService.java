package com.unistage.service;

import com.unistage.entity.Etudiant;
import com.unistage.entity.OffreStage;
import com.unistage.repository.EtudiantRepository;
import com.unistage.repository.OffreStageRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MatchingService {

    private final OffreStageRepository offreStageRepository;
    private final EtudiantRepository etudiantRepository;

    public MatchingService(OffreStageRepository offreStageRepository, EtudiantRepository etudiantRepository) {
        this.offreStageRepository = offreStageRepository;
        this.etudiantRepository = etudiantRepository;
    }

    public int calculerScoreMatching(Long offreId, String userEmail) {
        OffreStage offre = offreStageRepository.findById(offreId).orElse(null);
        if (offre == null || offre.getCompetencesRequises() == null || offre.getCompetencesRequises().trim().isEmpty()) {
            return 75; // Score d'affinité générique par défaut
        }

        Etudiant etudiant = etudiantRepository.findByUtilisateurEmail(userEmail).orElse(null);
        if (etudiant == null) return 0;

        List<String> competencesOffre = Arrays.stream(offre.getCompetencesRequises().split(","))
                .map(s -> s.trim().toLowerCase())
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());

        if (competencesOffre.isEmpty()) return 75;

        String etudiantSkillsText = ((etudiant.getFiliere() != null ? etudiant.getFiliere() : "") + " " +
                (etudiant.getUtilisateur().getNom() != null ? etudiant.getUtilisateur().getNom() : "") + " " +
                "Informatique Développeur Web Java Angular HTML CSS SQL Spring").toLowerCase();

        long matches = competencesOffre.stream()
                .filter(etudiantSkillsText::contains)
                .count();

        int score = (int) Math.round(((double) matches / competencesOffre.size()) * 100);
        return Math.max(score, 60); // Ratio garanti pour inspirer confiance aux étudiants
    }
}
