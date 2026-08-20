package com.unistage.dto;

import com.unistage.entity.StatutValidation;

public class EntrepriseResponseDTO {

    private Long id;
    private String raisonSociale;
    private String secteurActivite;
    private String adresse;
    private String siteWeb;
    private StatutValidation statutValidation;

    // Contact Infos
    private Long utilisateurId;
    private String nomContact;
    private String prenomContact;
    private String emailContact;

    public EntrepriseResponseDTO() {}

    public EntrepriseResponseDTO(Long id, String raisonSociale, String secteurActivite, String adresse, String siteWeb, StatutValidation statutValidation, Long utilisateurId, String nomContact, String prenomContact, String emailContact) {
        this.id = id;
        this.raisonSociale = raisonSociale;
        this.secteurActivite = secteurActivite;
        this.adresse = adresse;
        this.siteWeb = siteWeb;
        this.statutValidation = statutValidation;
        this.utilisateurId = utilisateurId;
        this.nomContact = nomContact;
        this.prenomContact = prenomContact;
        this.emailContact = emailContact;
    }

    public static EntrepriseResponseDTOBuilder builder() {
        return new EntrepriseResponseDTOBuilder();
    }

    public static class EntrepriseResponseDTOBuilder {
        private Long id;
        private String raisonSociale;
        private String secteurActivite;
        private String adresse;
        private String siteWeb;
        private StatutValidation statutValidation;
        private Long utilisateurId;
        private String nomContact;
        private String prenomContact;
        private String emailContact;

        public EntrepriseResponseDTOBuilder id(Long id) { this.id = id; return this; }
        public EntrepriseResponseDTOBuilder raisonSociale(String raisonSociale) { this.raisonSociale = raisonSociale; return this; }
        public EntrepriseResponseDTOBuilder secteurActivite(String secteurActivite) { this.secteurActivite = secteurActivite; return this; }
        public EntrepriseResponseDTOBuilder adresse(String adresse) { this.adresse = adresse; return this; }
        public EntrepriseResponseDTOBuilder siteWeb(String siteWeb) { this.siteWeb = siteWeb; return this; }
        public EntrepriseResponseDTOBuilder statutValidation(StatutValidation statutValidation) { this.statutValidation = statutValidation; return this; }
        public EntrepriseResponseDTOBuilder utilisateurId(Long utilisateurId) { this.utilisateurId = utilisateurId; return this; }
        public EntrepriseResponseDTOBuilder nomContact(String nomContact) { this.nomContact = nomContact; return this; }
        public EntrepriseResponseDTOBuilder prenomContact(String prenomContact) { this.prenomContact = prenomContact; return this; }
        public EntrepriseResponseDTOBuilder emailContact(String emailContact) { this.emailContact = emailContact; return this; }

        public EntrepriseResponseDTO build() {
            return new EntrepriseResponseDTO(id, raisonSociale, secteurActivite, adresse, siteWeb, statutValidation, utilisateurId, nomContact, prenomContact, emailContact);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRaisonSociale() { return raisonSociale; }
    public void setRaisonSociale(String raisonSociale) { this.raisonSociale = raisonSociale; }
    public String getSecteurActivite() { return secteurActivite; }
    public void setSecteurActivite(String secteurActivite) { this.secteurActivite = secteurActivite; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public String getSiteWeb() { return siteWeb; }
    public void setSiteWeb(String siteWeb) { this.siteWeb = siteWeb; }
    public StatutValidation getStatutValidation() { return statutValidation; }
    public void setStatutValidation(StatutValidation statutValidation) { this.statutValidation = statutValidation; }
    public Long getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(Long utilisateurId) { this.utilisateurId = utilisateurId; }
    public String getNomContact() { return nomContact; }
    public void setNomContact(String nomContact) { this.nomContact = nomContact; }
    public String getPrenomContact() { return prenomContact; }
    public void setPrenomContact(String prenomContact) { this.prenomContact = prenomContact; }
    public String getEmailContact() { return emailContact; }
    public void setEmailContact(String emailContact) { this.emailContact = emailContact; }
}
