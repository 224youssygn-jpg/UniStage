package com.unistage.controller;

import com.unistage.dto.NotificationResponseDTO;
import com.unistage.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponseDTO>> getMesNotifications(Authentication authentication) {
        return ResponseEntity.ok(notificationService.getMesNotifications(authentication.getName()));
    }

    @GetMapping("/non-lues/count")
    public ResponseEntity<Long> getNonLuesCount(Authentication authentication) {
        return ResponseEntity.ok(notificationService.getNonLuesCount(authentication.getName()));
    }

    @PatchMapping("/{id}/lire")
    public ResponseEntity<Void> marquerCommeLue(@PathVariable Long id, Authentication authentication) {
        notificationService.marquerCommeLue(id, authentication.getName());
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/tout-lire")
    public ResponseEntity<Void> marquerToutCommeLu(Authentication authentication) {
        notificationService.marquerToutCommeLu(authentication.getName());
        return ResponseEntity.ok().build();
    }
}
