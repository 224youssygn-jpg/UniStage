package com.unistage.controller;

import com.unistage.dto.CandidatureRequestDTO;
import com.unistage.dto.CandidatureResponseDTO;
import com.unistage.dto.StatutUpdateDTO;
import com.unistage.service.CandidatureService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CandidatureController {

    private final CandidatureService candidatureService;

    public CandidatureController(CandidatureService candidatureService) {
        this.candidatureService = candidatureService;
    }

    @PostMapping("/candidatures")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<CandidatureResponseDTO> postuler(
            @Valid @RequestBody CandidatureRequestDTO request,
            Authentication authentication) {
        CandidatureResponseDTO response = candidatureService.postuler(request, authentication.getName());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/candidatures/mes-candidatures")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<List<CandidatureResponseDTO>> getMesCandidatures(Authentication authentication) {
        return ResponseEntity.ok(candidatureService.getMesCandidatures(authentication.getName()));
    }

    @GetMapping("/candidatures/entreprise")
    @PreAuthorize("hasAnyRole('ENTREPRISE', 'ADMIN')")
    public ResponseEntity<List<CandidatureResponseDTO>> getCandidaturesEntreprise(Authentication authentication) {
        return ResponseEntity.ok(candidatureService.getCandidaturesEntreprise(authentication.getName()));
    }

    @GetMapping("/offres/{id}/candidatures")
    @PreAuthorize("hasAnyRole('ENTREPRISE', 'ADMIN')")
    public ResponseEntity<List<CandidatureResponseDTO>> getCandidaturesParOffre(
            @PathVariable Long id,
            Authentication authentication) {
        return ResponseEntity.ok(candidatureService.getCandidaturesParOffre(id, authentication.getName()));
    }

    @PatchMapping("/candidatures/{id}/statut")
    @PreAuthorize("hasAnyRole('ENTREPRISE', 'ADMIN')")
    public ResponseEntity<CandidatureResponseDTO> updateStatut(
            @PathVariable Long id,
            @Valid @RequestBody StatutUpdateDTO request,
            Authentication authentication) {
        CandidatureResponseDTO response = candidatureService.updateStatutCandidature(id, request.getStatut(), authentication.getName());
        return ResponseEntity.ok(response);
    }
}
