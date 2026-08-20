package com.unistage.controller;

import com.unistage.dto.OffreStageRequestDTO;
import com.unistage.dto.OffreStageResponseDTO;
import com.unistage.service.OffreStageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/offres")
public class OffreStageController {

    private final OffreStageService offreStageService;
    private final com.unistage.service.MatchingService matchingService;

    public OffreStageController(OffreStageService offreStageService, com.unistage.service.MatchingService matchingService) {
        this.offreStageService = offreStageService;
        this.matchingService = matchingService;
    }

    @GetMapping("/{id}/matching")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<java.util.Map<String, Integer>> getMatchingScore(@PathVariable Long id, Authentication authentication) {
        int score = matchingService.calculerScoreMatching(id, authentication.getName());
        return ResponseEntity.ok(java.util.Map.of("score", score));
    }

    @GetMapping
    public ResponseEntity<List<OffreStageResponseDTO>> getAllOffresOuvertes() {
        return ResponseEntity.ok(offreStageService.getAllOffresOuvertes());
    }

    @GetMapping("/mes-offres")
    @PreAuthorize("hasRole('ENTREPRISE')")
    public ResponseEntity<List<OffreStageResponseDTO>> getMesOffres(Authentication authentication) {
        return ResponseEntity.ok(offreStageService.getMesOffresEntreprise(authentication.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OffreStageResponseDTO> getOffreById(@PathVariable Long id) {
        return ResponseEntity.ok(offreStageService.getOffreById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ENTREPRISE', 'ADMIN')")
    public ResponseEntity<OffreStageResponseDTO> createOffre(
            @Valid @RequestBody OffreStageRequestDTO request,
            Authentication authentication) {
        OffreStageResponseDTO response = offreStageService.createOffreStage(request, authentication.getName());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ENTREPRISE', 'ADMIN')")
    public ResponseEntity<OffreStageResponseDTO> updateOffre(
            @PathVariable Long id,
            @Valid @RequestBody OffreStageRequestDTO request,
            Authentication authentication) {
        OffreStageResponseDTO response = offreStageService.updateOffreStage(id, request, authentication.getName());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ENTREPRISE', 'ADMIN')")
    public ResponseEntity<Void> deleteOffre(
            @PathVariable Long id,
            Authentication authentication) {
        offreStageService.deleteOffreStage(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
