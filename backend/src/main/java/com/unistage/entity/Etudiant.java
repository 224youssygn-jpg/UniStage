package com.unistage.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "etudiants")
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String matricule;

    private String ine; // Identifiant National Étudiant

    private String filiere;
    private String niveau;
    private String telephone;
    private String cv;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "utilisateur_id", referencedColumnName = "id", nullable = false)
    private Utilisateur utilisateur;

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Candidature> candidatures = new ArrayList<>();

    public Etudiant() {}

    public Etudiant(Long id, String matricule, String ine, String filiere, String niveau, String telephone, String cv, Utilisateur utilisateur, List<Candidature> candidatures) {
        this.id = id;
        this.matricule = matricule;
        this.ine = ine;
        this.filiere = filiere;
        this.niveau = niveau;
        this.telephone = telephone;
        this.cv = cv;
        this.utilisateur = utilisateur;
        this.candidatures = candidatures != null ? candidatures : new ArrayList<>();
    }

    public static EtudiantBuilder builder() {
        return new EtudiantBuilder();
    }

    public static class EtudiantBuilder {
        private Long id;
        private String matricule;
        private String ine;
        private String filiere;
        private String niveau;
        private String telephone;
        private String cv;
        private Utilisateur utilisateur;
        private List<Candidature> candidatures = new ArrayList<>();

        public EtudiantBuilder id(Long id) { this.id = id; return this; }
        public EtudiantBuilder matricule(String matricule) { this.matricule = matricule; return this; }
        public EtudiantBuilder ine(String ine) { this.ine = ine; return this; }
        public EtudiantBuilder filiere(String filiere) { this.filiere = filiere; return this; }
        public EtudiantBuilder niveau(String niveau) { this.niveau = niveau; return this; }
        public EtudiantBuilder telephone(String telephone) { this.telephone = telephone; return this; }
        public EtudiantBuilder cv(String cv) { this.cv = cv; return this; }
        public EtudiantBuilder utilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; return this; }
        public EtudiantBuilder candidatures(List<Candidature> candidatures) { this.candidatures = candidatures; return this; }

        public Etudiant build() {
            return new Etudiant(id, matricule, ine, filiere, niveau, telephone, cv, utilisateur, candidatures);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public String getIne() { return ine; }
    public void setIne(String ine) { this.ine = ine; }
    public String getFiliere() { return filiere; }
    public void setFiliere(String filiere) { this.filiere = filiere; }
    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getCv() { return cv; }
    public void setCv(String cv) { this.cv = cv; }
    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }
    public List<Candidature> getCandidatures() { return candidatures; }
    public void setCandidatures(List<Candidature> candidatures) { this.candidatures = candidatures; }
}
