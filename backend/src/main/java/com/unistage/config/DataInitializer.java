package com.unistage.config;

import com.unistage.entity.Role;
import com.unistage.entity.Utilisateur;
import com.unistage.repository.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Création automatique du compte Administrateur par défaut si aucun compte ADMIN n'existe
        if (!utilisateurRepository.existsByEmail("admin@unistage.edu.gn")) {
            Utilisateur admin = Utilisateur.builder()
                    .email("admin@unistage.edu.gn")
                    .motDePasse(passwordEncoder.encode("admin123"))
                    .nom("Administrateur")
                    .prenom("UniStage")
                    .role(Role.ADMIN)
                    .build();

            utilisateurRepository.save(admin);
            System.out.println("✅ Compte Administrateur par défaut créé : admin@unistage.edu.gn / admin123");
        }
    }
}
