package com.unistage.controller;

import com.unistage.dto.EntrepriseResponseDTO;
import com.unistage.dto.OffreStageResponseDTO;
import com.unistage.dto.StatistiquesDTO;
import com.unistage.dto.ValidationStatutDTO;
import com.unistage.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/statistiques")
    public ResponseEntity<StatistiquesDTO> getStatistiques() {
        return ResponseEntity.ok(adminService.getStatistiques());
    }

    @GetMapping("/entreprises")
    public ResponseEntity<List<EntrepriseResponseDTO>> getEntreprises() {
        return ResponseEntity.ok(adminService.getAllEntreprises());
    }

    @PatchMapping("/entreprises/{id}/valider")
    public ResponseEntity<EntrepriseResponseDTO> validerEntreprise(
            @PathVariable Long id,
            @Valid @RequestBody ValidationStatutDTO request) {
        EntrepriseResponseDTO response = adminService.validerEntreprise(id, request.getStatutValidation());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/offres")
    public ResponseEntity<List<OffreStageResponseDTO>> getOffresSupervision() {
        return ResponseEntity.ok(adminService.getAllOffresSupervision());
    }

    @DeleteMapping("/offres/{id}")
    public ResponseEntity<Void> supprimerOffre(@PathVariable Long id) {
        adminService.supprimerOffre(id);
        return ResponseEntity.noContent().build();
    }
}
