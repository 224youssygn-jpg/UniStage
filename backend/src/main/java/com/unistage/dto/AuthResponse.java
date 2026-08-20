package com.unistage.dto;

import com.unistage.entity.Role;

public class AuthResponse {
    private String token;
    private String tokenType = "Bearer";
    private Long id;
    private String email;
    private String nom;
    private String prenom;
    private Role role;
    private Long specificProfileId;

    public AuthResponse() {}

    public AuthResponse(String token, String tokenType, Long id, String email, String nom, String prenom, Role role, Long specificProfileId) {
        this.token = token;
        this.tokenType = tokenType != null ? tokenType : "Bearer";
        this.id = id;
        this.email = email;
        this.nom = nom;
        this.prenom = prenom;
        this.role = role;
        this.specificProfileId = specificProfileId;
    }

    public static AuthResponseBuilder builder() {
        return new AuthResponseBuilder();
    }

    public static class AuthResponseBuilder {
        private String token;
        private String tokenType = "Bearer";
        private Long id;
        private String email;
        private String nom;
        private String prenom;
        private Role role;
        private Long specificProfileId;

        public AuthResponseBuilder token(String token) { this.token = token; return this; }
        public AuthResponseBuilder tokenType(String tokenType) { this.tokenType = tokenType; return this; }
        public AuthResponseBuilder id(Long id) { this.id = id; return this; }
        public AuthResponseBuilder email(String email) { this.email = email; return this; }
        public AuthResponseBuilder nom(String nom) { this.nom = nom; return this; }
        public AuthResponseBuilder prenom(String prenom) { this.prenom = prenom; return this; }
        public AuthResponseBuilder role(Role role) { this.role = role; return this; }
        public AuthResponseBuilder specificProfileId(Long specificProfileId) { this.specificProfileId = specificProfileId; return this; }

        public AuthResponse build() {
            return new AuthResponse(token, tokenType, id, email, nom, prenom, role, specificProfileId);
        }
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public Long getSpecificProfileId() { return specificProfileId; }
    public void setSpecificProfileId(Long specificProfileId) { this.specificProfileId = specificProfileId; }
}
