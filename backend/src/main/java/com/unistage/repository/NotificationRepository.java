package com.unistage.repository;

import com.unistage.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUtilisateurEmailOrderByDateCreationDesc(String email);
    long countByUtilisateurEmailAndLueFalse(String email);
}
