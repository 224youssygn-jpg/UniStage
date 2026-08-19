package com.unistage.repository;

import com.unistage.entity.Entreprise;
import com.unistage.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
    Optional<Entreprise> findByUtilisateur(Utilisateur utilisateur);
    Optional<Entreprise> findByUtilisateurEmail(String email);
}
