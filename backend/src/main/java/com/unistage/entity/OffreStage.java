package com.unistage.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "offres_stage")
public class OffreStage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(columnDefinition = "TEXT")
    private String competencesRequises;

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String lieu;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutOffre statut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entreprise_id", nullable = false)
    private Entreprise entreprise;

    @OneToMany(mappedBy = "offreStage", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Candidature> candidatures = new ArrayList<>();

    public OffreStage() {}

    public OffreStage(Long id, String titre, String description, String competencesRequises, LocalDate dateDebut, LocalDate dateFin, String lieu, StatutOffre statut, Entreprise entreprise, List<Candidature> candidatures) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.competencesRequises = competencesRequises;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.lieu = lieu;
        this.statut = statut;
        this.entreprise = entreprise;
        this.candidatures = candidatures != null ? candidatures : new ArrayList<>();
    }

    public static OffreStageBuilder builder() {
        return new OffreStageBuilder();
    }

    public static class OffreStageBuilder {
        private Long id;
        private String titre;
        private String description;
        private String competencesRequises;
        private LocalDate dateDebut;
        private LocalDate dateFin;
        private String lieu;
        private StatutOffre statut;
        private Entreprise entreprise;
        private List<Candidature> candidatures = new ArrayList<>();

        public OffreStageBuilder id(Long id) { this.id = id; return this; }
        public OffreStageBuilder titre(String titre) { this.titre = titre; return this; }
        public OffreStageBuilder description(String description) { this.description = description; return this; }
        public OffreStageBuilder competencesRequises(String competencesRequises) { this.competencesRequises = competencesRequises; return this; }
        public OffreStageBuilder dateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; return this; }
        public OffreStageBuilder dateFin(LocalDate dateFin) { this.dateFin = dateFin; return this; }
        public OffreStageBuilder lieu(String lieu) { this.lieu = lieu; return this; }
        public OffreStageBuilder statut(StatutOffre statut) { this.statut = statut; return this; }
        public OffreStageBuilder entreprise(Entreprise entreprise) { this.entreprise = entreprise; return this; }
        public OffreStageBuilder candidatures(List<Candidature> candidatures) { this.candidatures = candidatures; return this; }

        public OffreStage build() {
            return new OffreStage(id, titre, description, competencesRequises, dateDebut, dateFin, lieu, statut, entreprise, candidatures);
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
    public Entreprise getEntreprise() { return entreprise; }
    public void setEntreprise(Entreprise entreprise) { this.entreprise = entreprise; }
    public List<Candidature> getCandidatures() { return candidatures; }
    public void setCandidatures(List<Candidature> candidatures) { this.candidatures = candidatures; }
}
