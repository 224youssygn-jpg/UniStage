package com.unistage.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "entreprises")
public class Entreprise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String raisonSociale;

    private String secteurActivite;
    private String adresse;
    private String siteWeb;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutValidation statutValidation;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "utilisateur_id", referencedColumnName = "id", nullable = false)
    private Utilisateur utilisateur;

    @OneToMany(mappedBy = "entreprise", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<OffreStage> offresStage = new ArrayList<>();

    public Entreprise() {}

    public Entreprise(Long id, String raisonSociale, String secteurActivite, String adresse, String siteWeb, StatutValidation statutValidation, Utilisateur utilisateur, List<OffreStage> offresStage) {
        this.id = id;
        this.raisonSociale = raisonSociale;
        this.secteurActivite = secteurActivite;
        this.adresse = adresse;
        this.siteWeb = siteWeb;
        this.statutValidation = statutValidation;
        this.utilisateur = utilisateur;
        this.offresStage = offresStage != null ? offresStage : new ArrayList<>();
    }

    public static EntrepriseBuilder builder() {
        return new EntrepriseBuilder();
    }

    public static class EntrepriseBuilder {
        private Long id;
        private String raisonSociale;
        private String secteurActivite;
        private String adresse;
        private String siteWeb;
        private StatutValidation statutValidation;
        private Utilisateur utilisateur;
        private List<OffreStage> offresStage = new ArrayList<>();

        public EntrepriseBuilder id(Long id) { this.id = id; return this; }
        public EntrepriseBuilder raisonSociale(String raisonSociale) { this.raisonSociale = raisonSociale; return this; }
        public EntrepriseBuilder secteurActivite(String secteurActivite) { this.secteurActivite = secteurActivite; return this; }
        public EntrepriseBuilder adresse(String adresse) { this.adresse = adresse; return this; }
        public EntrepriseBuilder siteWeb(String siteWeb) { this.siteWeb = siteWeb; return this; }
        public EntrepriseBuilder statutValidation(StatutValidation statutValidation) { this.statutValidation = statutValidation; return this; }
        public EntrepriseBuilder utilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; return this; }
        public EntrepriseBuilder offresStage(List<OffreStage> offresStage) { this.offresStage = offresStage; return this; }

        public Entreprise build() {
            return new Entreprise(id, raisonSociale, secteurActivite, adresse, siteWeb, statutValidation, utilisateur, offresStage);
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
    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }
    public List<OffreStage> getOffresStage() { return offresStage; }
    public void setOffresStage(List<OffreStage> offresStage) { this.offresStage = offresStage; }
}
