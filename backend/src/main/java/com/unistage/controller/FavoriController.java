package com.unistage.controller;

import com.unistage.dto.OffreStageResponseDTO;
import com.unistage.service.FavoriService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favoris")
@PreAuthorize("hasRole('ETUDIANT')")
public class FavoriController {

    private final FavoriService favoriService;

    public FavoriController(FavoriService favoriService) {
        this.favoriService = favoriService;
    }

    @GetMapping
    public ResponseEntity<List<OffreStageResponseDTO>> getMesFavoris(Authentication authentication) {
        return ResponseEntity.ok(favoriService.getMesFavoris(authentication.getName()));
    }

    @GetMapping("/ids")
    public ResponseEntity<List<Long>> getMesFavorisIds(Authentication authentication) {
        return ResponseEntity.ok(favoriService.getMesFavorisIds(authentication.getName()));
    }

    @PostMapping("/{offreId}")
    public ResponseEntity<Void> ajouterFavori(@PathVariable Long offreId, Authentication authentication) {
        favoriService.ajouterFavori(offreId, authentication.getName());
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{offreId}")
    public ResponseEntity<Void> supprimerFavori(@PathVariable Long offreId, Authentication authentication) {
        favoriService.supprimerFavori(offreId, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
