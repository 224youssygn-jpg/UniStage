package com.unistage.dto;

import java.time.LocalDateTime;

public class NotificationResponseDTO {

    private Long id;
    private String message;
    private boolean lue;
    private LocalDateTime dateCreation;
    private String lien;

    public NotificationResponseDTO() {}

    public NotificationResponseDTO(Long id, String message, boolean lue, LocalDateTime dateCreation, String lien) {
        this.id = id;
        this.message = message;
        this.lue = lue;
        this.dateCreation = dateCreation;
        this.lien = lien;
    }

    public static NotificationResponseDTOBuilder builder() {
        return new NotificationResponseDTOBuilder();
    }

    public static class NotificationResponseDTOBuilder {
        private Long id;
        private String message;
        private boolean lue;
        private LocalDateTime dateCreation;
        private String lien;

        public NotificationResponseDTOBuilder id(Long id) { this.id = id; return this; }
        public NotificationResponseDTOBuilder message(String message) { this.message = message; return this; }
        public NotificationResponseDTOBuilder lue(boolean lue) { this.lue = lue; return this; }
        public NotificationResponseDTOBuilder dateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; return this; }
        public NotificationResponseDTOBuilder lien(String lien) { this.lien = lien; return this; }

        public NotificationResponseDTO build() {
            return new NotificationResponseDTO(id, message, lue, dateCreation, lien);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public boolean isLue() { return lue; }
    public void setLue(boolean lue) { this.lue = lue; }
    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
    public String getLien() { return lien; }
    public void setLien(String lien) { this.lien = lien; }
}
