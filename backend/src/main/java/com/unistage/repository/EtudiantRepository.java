package com.unistage.repository;

import com.unistage.entity.Etudiant;
import com.unistage.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByUtilisateur(Utilisateur utilisateur);
    Optional<Etudiant> findByUtilisateurEmail(String email);
    Boolean existsByMatricule(String matricule);
}
