package com.unistage.repository;

import com.unistage.entity.Entreprise;
import com.unistage.entity.OffreStage;
import com.unistage.entity.StatutOffre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OffreStageRepository extends JpaRepository<OffreStage, Long> {
    List<OffreStage> findByStatut(StatutOffre statut);
    List<OffreStage> findByEntreprise(Entreprise entreprise);
    List<OffreStage> findByEntrepriseUtilisateurEmail(String email);
    List<OffreStage> findByEntrepriseSecteurActivite(String secteurActivite);
}
