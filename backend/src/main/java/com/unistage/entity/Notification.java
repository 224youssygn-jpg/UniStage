package com.unistage.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    @Column(nullable = false, length = 500)
    private String message;

    private boolean lue = false;

    private LocalDateTime dateCreation;

    private String lien;

    public Notification() {}

    public Notification(Long id, Utilisateur utilisateur, String message, boolean lue, LocalDateTime dateCreation, String lien) {
        this.id = id;
        this.utilisateur = utilisateur;
        this.message = message;
        this.lue = lue;
        this.dateCreation = dateCreation;
        this.lien = lien;
    }

    public static NotificationBuilder builder() {
        return new NotificationBuilder();
    }

    public static class NotificationBuilder {
        private Long id;
        private Utilisateur utilisateur;
        private String message;
        private boolean lue = false;
        private LocalDateTime dateCreation;
        private String lien;

        public NotificationBuilder id(Long id) { this.id = id; return this; }
        public NotificationBuilder utilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; return this; }
        public NotificationBuilder message(String message) { this.message = message; return this; }
        public NotificationBuilder lue(boolean lue) { this.lue = lue; return this; }
        public NotificationBuilder dateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; return this; }
        public NotificationBuilder lien(String lien) { this.lien = lien; return this; }

        public Notification build() {
            return new Notification(id, utilisateur, message, lue, dateCreation, lien);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public boolean isLue() { return lue; }
    public void setLue(boolean lue) { this.lue = lue; }
    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
    public String getLien() { return lien; }
    public void setLien(String lien) { this.lien = lien; }
}
