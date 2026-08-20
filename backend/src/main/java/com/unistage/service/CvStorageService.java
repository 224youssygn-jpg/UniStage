package com.unistage.service;

import com.unistage.entity.Etudiant;
import com.unistage.exception.BadRequestException;
import com.unistage.exception.ResourceNotFoundException;
import com.unistage.repository.EtudiantRepository;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.*;

@Service
public class CvStorageService {

    private final Path storageLocation = Paths.get("uploads/cv").toAbsolutePath().normalize();
    private final EtudiantRepository etudiantRepository;

    public CvStorageService(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
        try {
            Files.createDirectories(this.storageLocation);
        } catch (IOException e) {
            throw new RuntimeException("Impossible de créer le répertoire de stockage des CVs", e);
        }
    }

    @Transactional
    public String storeCv(String userEmail, MultipartFile file) {
        if (file.isEmpty()) {
            throw new BadRequestException("Veuillez sélectionner un fichier CV à envoyer");
        }

        // Validation taille < 5 Mo
        if (file.getSize() > 5 * 1024 * 1024) {
            throw new BadRequestException("Le fichier CV ne doit pas dépasser la taille maximale de 5 Mo");
        }

        // Validation du type PDF
        String contentType = file.getContentType();
        String originalName = file.getOriginalFilename();
        if (contentType == null || (!contentType.equalsIgnoreCase("application/pdf") && (originalName == null || !originalName.toLowerCase().endsWith(".pdf")))) {
            throw new BadRequestException("Seuls les fichiers au format PDF sont autorisés pour le CV");
        }

        Etudiant etudiant = etudiantRepository.findByUtilisateurEmail(userEmail)
                .orElseThrow(() -> new BadRequestException("Profil étudiant non trouvé"));

        String fileName = "cv_etudiant_" + etudiant.getId() + "_" + System.currentTimeMillis() + ".pdf";

        try {
            Path targetLocation = this.storageLocation.resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            // Mettre à jour le chemin du CV dans l'entité
            String cvUrl = "http://localhost:8081/api/etudiants/cv/" + etudiant.getId();
            etudiant.setCv(cvUrl);
            etudiantRepository.save(etudiant);

            return cvUrl;
        } catch (IOException ex) {
            throw new RuntimeException("Échec de l'enregistrement du fichier CV sur le disque", ex);
        }
    }

    public Resource loadCvAsResource(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new ResourceNotFoundException("Etudiant", "id", etudiantId));

        try {
            // Rechercher le dernier fichier correspondant à l'étudiant
            try (var stream = Files.list(this.storageLocation)) {
                Path cvPath = stream
                        .filter(p -> p.getFileName().toString().startsWith("cv_etudiant_" + etudiantId + "_"))
                        .findFirst()
                        .orElse(null);

                if (cvPath != null && Files.exists(cvPath)) {
                    Resource resource = new UrlResource(cvPath.toUri());
                    if (resource.exists()) {
                        return resource;
                    }
                }
            }
            throw new ResourceNotFoundException("Fichier CV non trouvé pour l'étudiant #" + etudiantId);
        } catch (MalformedURLException ex) {
            throw new ResourceNotFoundException("Fichier CV introuvable");
        } catch (IOException ex) {
            throw new RuntimeException("Erreur d'accès au fichier CV", ex);
        }
    }
}
