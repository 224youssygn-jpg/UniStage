package com.unistage.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "favoris")
public class Favori {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "offre_stage_id", nullable = false)
    private OffreStage offreStage;

    private LocalDateTime dateAjout;

    public Favori() {}

    public Favori(Long id, Etudiant etudiant, OffreStage offreStage, LocalDateTime dateAjout) {
        this.id = id;
        this.etudiant = etudiant;
        this.offreStage = offreStage;
        this.dateAjout = dateAjout;
    }

    public static FavoriBuilder builder() {
        return new FavoriBuilder();
    }

    public static class FavoriBuilder {
        private Long id;
        private Etudiant etudiant;
        private OffreStage offreStage;
        private LocalDateTime dateAjout;

        public FavoriBuilder id(Long id) { this.id = id; return this; }
        public FavoriBuilder etudiant(Etudiant etudiant) { this.etudiant = etudiant; return this; }
        public FavoriBuilder offreStage(OffreStage offreStage) { this.offreStage = offreStage; return this; }
        public FavoriBuilder dateAjout(LocalDateTime dateAjout) { this.dateAjout = dateAjout; return this; }

        public Favori build() {
            return new Favori(id, etudiant, offreStage, dateAjout);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }
    public OffreStage getOffreStage() { return offreStage; }
    public void setOffreStage(OffreStage offreStage) { this.offreStage = offreStage; }
    public LocalDateTime getDateAjout() { return dateAjout; }
    public void setDateAjout(LocalDateTime dateAjout) { this.dateAjout = dateAjout; }
}
