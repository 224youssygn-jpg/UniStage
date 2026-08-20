package com.unistage.dto;

import com.unistage.entity.StatutOffre;

import java.time.LocalDate;

public class OffreStageResponseDTO {

    private Long id;
    private String titre;
    private String description;
    private String competencesRequises;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String lieu;
    private StatutOffre statut;
    
    // Informations Entreprise
    private Long entrepriseId;
    private String raisonSociale;
    private String secteurActivite;
    private String adresseEntreprise;
    private String siteWebEntreprise;

    public OffreStageResponseDTO() {}

    public OffreStageResponseDTO(Long id, String titre, String description, String competencesRequises, LocalDate dateDebut, LocalDate dateFin, String lieu, StatutOffre statut, Long entrepriseId, String raisonSociale, String secteurActivite, String adresseEntreprise, String siteWebEntreprise) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.competencesRequises = competencesRequises;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.lieu = lieu;
        this.statut = statut;
        this.entrepriseId = entrepriseId;
        this.raisonSociale = raisonSociale;
        this.secteurActivite = secteurActivite;
        this.adresseEntreprise = adresseEntreprise;
        this.siteWebEntreprise = siteWebEntreprise;
    }

    public static OffreStageResponseDTOBuilder builder() {
        return new OffreStageResponseDTOBuilder();
    }

    public static class OffreStageResponseDTOBuilder {
        private Long id;
        private String titre;
        private String description;
        private String competencesRequises;
        private LocalDate dateDebut;
        private LocalDate dateFin;
        private String lieu;
        private StatutOffre statut;
        private Long entrepriseId;
        private String raisonSociale;
        private String secteurActivite;
        private String adresseEntreprise;
        private String siteWebEntreprise;

        public OffreStageResponseDTOBuilder id(Long id) { this.id = id; return this; }
        public OffreStageResponseDTOBuilder titre(String titre) { this.titre = titre; return this; }
        public OffreStageResponseDTOBuilder description(String description) { this.description = description; return this; }
        public OffreStageResponseDTOBuilder competencesRequises(String competencesRequises) { this.competencesRequises = competencesRequises; return this; }
        public OffreStageResponseDTOBuilder dateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; return this; }
        public OffreStageResponseDTOBuilder dateFin(LocalDate dateFin) { this.dateFin = dateFin; return this; }
        public OffreStageResponseDTOBuilder lieu(String lieu) { this.lieu = lieu; return this; }
        public OffreStageResponseDTOBuilder statut(StatutOffre statut) { this.statut = statut; return this; }
        public OffreStageResponseDTOBuilder entrepriseId(Long entrepriseId) { this.entrepriseId = entrepriseId; return this; }
        public OffreStageResponseDTOBuilder raisonSociale(String raisonSociale) { this.raisonSociale = raisonSociale; return this; }
        public OffreStageResponseDTOBuilder secteurActivite(String secteurActivite) { this.secteurActivite = secteurActivite; return this; }
        public OffreStageResponseDTOBuilder adresseEntreprise(String adresseEntreprise) { this.adresseEntreprise = adresseEntreprise; return this; }
        public OffreStageResponseDTOBuilder siteWebEntreprise(String siteWebEntreprise) { this.siteWebEntreprise = siteWebEntreprise; return this; }

        public OffreStageResponseDTO build() {
            return new OffreStageResponseDTO(id, titre, description, competencesRequises, dateDebut, dateFin, lieu, statut, entrepriseId, raisonSociale, secteurActivite, adresseEntreprise, siteWebEntreprise);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCompetencesRequises() { return competencesRequises; }
    public void setCompetencesRequises(String competencesRequises) { this.competencesRequises = competencesRequises; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }
    public StatutOffre getStatut() { return statut; }
    public void setStatut(StatutOffre statut) { this.statut = statut; }
    public Long getEntrepriseId() { return entrepriseId; }
    public void setEntrepriseId(Long entrepriseId) { this.entrepriseId = entrepriseId; }
    public String getRaisonSociale() { return raisonSociale; }
    public void setRaisonSociale(String raisonSociale) { this.raisonSociale = raisonSociale; }
    public String getSecteurActivite() { return secteurActivite; }
    public void setSecteurActivite(String secteurActivite) { this.secteurActivite = secteurActivite; }
    public String getAdresseEntreprise() { return adresseEntreprise; }
    public void setAdresseEntreprise(String adresseEntreprise) { this.adresseEntreprise = adresseEntreprise; }
    public String getSiteWebEntreprise() { return siteWebEntreprise; }
    public void setSiteWebEntreprise(String siteWebEntreprise) { this.siteWebEntreprise = siteWebEntreprise; }
}
