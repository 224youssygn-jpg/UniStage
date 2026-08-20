package com.unistage.repository;

import com.unistage.entity.Etudiant;
import com.unistage.entity.Favori;
import com.unistage.entity.OffreStage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriRepository extends JpaRepository<Favori, Long> {
    List<Favori> findByEtudiantUtilisateurEmail(String email);
    boolean existsByEtudiantAndOffreStage(Etudiant etudiant, OffreStage offreStage);
    Optional<Favori> findByEtudiantAndOffreStage(Etudiant etudiant, OffreStage offreStage);
    void deleteByEtudiantAndOffreStage(Etudiant etudiant, OffreStage offreStage);
}
