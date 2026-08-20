package com.unistage.controller;

import com.unistage.repository.EtudiantRepository;
import com.unistage.service.CvStorageService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final CvStorageService cvStorageService;
    private final EtudiantRepository etudiantRepository;

    public EtudiantController(CvStorageService cvStorageService, EtudiantRepository etudiantRepository) {
        this.cvStorageService = cvStorageService;
        this.etudiantRepository = etudiantRepository;
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<Map<String, Object>> getMonProfil(Authentication authentication) {
        var etudiant = etudiantRepository.findByUtilisateurEmail(authentication.getName()).orElse(null);
        if (etudiant == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(Map.of(
            "id", etudiant.getId(),
            "matricule", etudiant.getMatricule() != null ? etudiant.getMatricule() : "",
            "ine", etudiant.getIne() != null ? etudiant.getIne() : "",
            "cvUrl", etudiant.getCv() != null ? etudiant.getCv() : ""
        ));
    }

    @PostMapping("/cv")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<Map<String, String>> uploadCv(@RequestParam("file") MultipartFile file, Authentication authentication) {
        String cvUrl = cvStorageService.storeCv(authentication.getName(), file);
        return ResponseEntity.ok(Map.of("cvUrl", cvUrl, "message", "CV téléversé avec succès !"));
    }

    @GetMapping("/cv/{etudiantId}")
    public ResponseEntity<Resource> getCv(@PathVariable Long etudiantId) {
        Resource resource = cvStorageService.loadCvAsResource(etudiantId);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }
}
