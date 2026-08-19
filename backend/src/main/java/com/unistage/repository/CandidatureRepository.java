package com.unistage.repository;

import com.unistage.entity.Candidature;
import com.unistage.entity.Etudiant;
import com.unistage.entity.OffreStage;
import com.unistage.entity.StatutCandidature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidatureRepository extends JpaRepository<Candidature, Long> {
    List<Candidature> findByEtudiant(Etudiant etudiant);
    List<Candidature> findByEtudiantUtilisateurEmail(String email);
    List<Candidature> findByOffreStage(OffreStage offreStage);
    List<Candidature> findByOffreStageEntrepriseUtilisateurEmail(String email);
    List<Candidature> findByStatut(StatutCandidature statut);
    boolean existsByEtudiantAndOffreStage(Etudiant etudiant, OffreStage offreStage);
}
