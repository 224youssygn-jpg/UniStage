package com.unistage.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "candidatures")
public class Candidature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dateSoumission;

    @Column(columnDefinition = "TEXT")
    private String lettreMotivation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutCandidature statut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "offre_stage_id", nullable = false)
    private OffreStage offreStage;

    public Candidature() {}

    public Candidature(Long id, LocalDateTime dateSoumission, String lettreMotivation, StatutCandidature statut, Etudiant etudiant, OffreStage offreStage) {
        this.id = id;
        this.dateSoumission = dateSoumission;
        this.lettreMotivation = lettreMotivation;
        this.statut = statut;
        this.etudiant = etudiant;
        this.offreStage = offreStage;
    }

    public static CandidatureBuilder builder() {
        return new CandidatureBuilder();
    }

    public static class CandidatureBuilder {
        private Long id;
        private LocalDateTime dateSoumission;
        private String lettreMotivation;
        private StatutCandidature statut;
        private Etudiant etudiant;
        private OffreStage offreStage;

        public CandidatureBuilder id(Long id) { this.id = id; return this; }
        public CandidatureBuilder dateSoumission(LocalDateTime dateSoumission) { this.dateSoumission = dateSoumission; return this; }
        public CandidatureBuilder lettreMotivation(String lettreMotivation) { this.lettreMotivation = lettreMotivation; return this; }
        public CandidatureBuilder statut(StatutCandidature statut) { this.statut = statut; return this; }
        public CandidatureBuilder etudiant(Etudiant etudiant) { this.etudiant = etudiant; return this; }
        public CandidatureBuilder offreStage(OffreStage offreStage) { this.offreStage = offreStage; return this; }

        public Candidature build() {
            return new Candidature(id, dateSoumission, lettreMotivation, statut, etudiant, offreStage);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getDateSoumission() { return dateSoumission; }
    public void setDateSoumission(LocalDateTime dateSoumission) { this.dateSoumission = dateSoumission; }
    public String getLettreMotivation() { return lettreMotivation; }
    public void setLettreMotivation(String lettreMotivation) { this.lettreMotivation = lettreMotivation; }
    public StatutCandidature getStatut() { return statut; }
    public void setStatut(StatutCandidature statut) { this.statut = statut; }
    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }
    public OffreStage getOffreStage() { return offreStage; }
    public void setOffreStage(OffreStage offreStage) { this.offreStage = offreStage; }
}
