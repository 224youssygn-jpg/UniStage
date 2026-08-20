package com.unistage.service;

import com.unistage.dto.NotificationResponseDTO;
import com.unistage.entity.Notification;
import com.unistage.entity.Role;
import com.unistage.entity.Utilisateur;
import com.unistage.exception.ResourceNotFoundException;
import com.unistage.repository.NotificationRepository;
import com.unistage.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UtilisateurRepository utilisateurRepository;

    public NotificationService(NotificationRepository notificationRepository, UtilisateurRepository utilisateurRepository) {
        this.notificationRepository = notificationRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    public List<NotificationResponseDTO> getMesNotifications(String email) {
        return notificationRepository.findByUtilisateurEmailOrderByDateCreationDesc(email).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public long getNonLuesCount(String email) {
        return notificationRepository.countByUtilisateurEmailAndLueFalse(email);
    }

    @Transactional
    public void marquerCommeLue(Long id, String email) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));

        if (notification.getUtilisateur().getEmail().equalsIgnoreCase(email)) {
            notification.setLue(true);
            notificationRepository.save(notification);
        }
    }

    @Transactional
    public void marquerToutCommeLu(String email) {
        List<Notification> notifs = notificationRepository.findByUtilisateurEmailOrderByDateCreationDesc(email);
        for (Notification notif : notifs) {
            if (!notif.isLue()) {
                notif.setLue(true);
            }
        }
        notificationRepository.saveAll(notifs);
    }

    @Transactional
    public void creerNotification(Utilisateur utilisateur, String message, String lien) {
        if (utilisateur == null) return;
        Notification notification = Notification.builder()
                .utilisateur(utilisateur)
                .message(message)
                .lien(lien)
                .lue(false)
                .dateCreation(LocalDateTime.now())
                .build();
        notificationRepository.save(notification);
    }

    @Transactional
    public void notifierAdmins(String message, String lien) {
        List<Utilisateur> admins = utilisateurRepository.findAll().stream()
                .filter(u -> u.getRole() == Role.ADMIN)
                .collect(Collectors.toList());
        for (Utilisateur admin : admins) {
            creerNotification(admin, message, lien);
        }
    }

    private NotificationResponseDTO mapToDTO(Notification notification) {
        return NotificationResponseDTO.builder()
                .id(notification.getId())
                .message(notification.getMessage())
                .lue(notification.isLue())
                .dateCreation(notification.getDateCreation())
                .lien(notification.getLien())
                .build();
    }
}
