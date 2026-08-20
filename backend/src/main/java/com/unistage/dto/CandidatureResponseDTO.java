package com.unistage.dto;

import com.unistage.entity.StatutCandidature;

import java.time.LocalDateTime;

public class CandidatureResponseDTO {

    private Long id;
    private LocalDateTime dateSoumission;
    private String lettreMotivation;
    private StatutCandidature statut;

    // Infos Étudiant
    private Long etudiantId;
    private String nomEtudiant;
    private String prenomEtudiant;
    private String emailEtudiant;
    private String matriculeEtudiant;
    private String ineEtudiant;
    private String filiereEtudiant;
    private String niveauEtudiant;
    private String telephoneEtudiant;
    private String cvEtudiant;

    // Infos OffreStage & Entreprise
    private Long offreStageId;
    private String titreOffre;
    private String lieuOffre;
    private Long entrepriseId;
    private String raisonSocialeEntreprise;

    public CandidatureResponseDTO() {}

    public CandidatureResponseDTO(Long id, LocalDateTime dateSoumission, String lettreMotivation, StatutCandidature statut, Long etudiantId, String nomEtudiant, String prenomEtudiant, String emailEtudiant, String matriculeEtudiant, String ineEtudiant, String filiereEtudiant, String niveauEtudiant, String telephoneEtudiant, String cvEtudiant, Long offreStageId, String titreOffre, String lieuOffre, Long entrepriseId, String raisonSocialeEntreprise) {
        this.id = id;
        this.dateSoumission = dateSoumission;
        this.lettreMotivation = lettreMotivation;
        this.statut = statut;
        this.etudiantId = etudiantId;
        this.nomEtudiant = nomEtudiant;
        this.prenomEtudiant = prenomEtudiant;
        this.emailEtudiant = emailEtudiant;
        this.matriculeEtudiant = matriculeEtudiant;
        this.ineEtudiant = ineEtudiant;
        this.filiereEtudiant = filiereEtudiant;
        this.niveauEtudiant = niveauEtudiant;
        this.telephoneEtudiant = telephoneEtudiant;
        this.cvEtudiant = cvEtudiant;
        this.offreStageId = offreStageId;
        this.titreOffre = titreOffre;
        this.lieuOffre = lieuOffre;
        this.entrepriseId = entrepriseId;
        this.raisonSocialeEntreprise = raisonSocialeEntreprise;
    }

    public static CandidatureResponseDTOBuilder builder() {
        return new CandidatureResponseDTOBuilder();
    }

    public static class CandidatureResponseDTOBuilder {
        private Long id;
        private LocalDateTime dateSoumission;
        private String lettreMotivation;
        private StatutCandidature statut;
        private Long etudiantId;
        private String nomEtudiant;
        private String prenomEtudiant;
        private String emailEtudiant;
        private String matriculeEtudiant;
        private String ineEtudiant;
        private String filiereEtudiant;
        private String niveauEtudiant;
        private String telephoneEtudiant;
        private String cvEtudiant;
        private Long offreStageId;
        private String titreOffre;
        private String lieuOffre;
        private Long entrepriseId;
        private String raisonSocialeEntreprise;

        public CandidatureResponseDTOBuilder id(Long id) { this.id = id; return this; }
        public CandidatureResponseDTOBuilder dateSoumission(LocalDateTime dateSoumission) { this.dateSoumission = dateSoumission; return this; }
        public CandidatureResponseDTOBuilder lettreMotivation(String lettreMotivation) { this.lettreMotivation = lettreMotivation; return this; }
        public CandidatureResponseDTOBuilder statut(StatutCandidature statut) { this.statut = statut; return this; }
        public CandidatureResponseDTOBuilder etudiantId(Long etudiantId) { this.etudiantId = etudiantId; return this; }
        public CandidatureResponseDTOBuilder nomEtudiant(String nomEtudiant) { this.nomEtudiant = nomEtudiant; return this; }
        public CandidatureResponseDTOBuilder prenomEtudiant(String prenomEtudiant) { this.prenomEtudiant = prenomEtudiant; return this; }
        public CandidatureResponseDTOBuilder emailEtudiant(String emailEtudiant) { this.emailEtudiant = emailEtudiant; return this; }
        public CandidatureResponseDTOBuilder matriculeEtudiant(String matriculeEtudiant) { this.matriculeEtudiant = matriculeEtudiant; return this; }
        public CandidatureResponseDTOBuilder ineEtudiant(String ineEtudiant) { this.ineEtudiant = ineEtudiant; return this; }
        public CandidatureResponseDTOBuilder filiereEtudiant(String filiereEtudiant) { this.filiereEtudiant = filiereEtudiant; return this; }
        public CandidatureResponseDTOBuilder niveauEtudiant(String niveauEtudiant) { this.niveauEtudiant = niveauEtudiant; return this; }
        public CandidatureResponseDTOBuilder telephoneEtudiant(String telephoneEtudiant) { this.telephoneEtudiant = telephoneEtudiant; return this; }
        public CandidatureResponseDTOBuilder cvEtudiant(String cvEtudiant) { this.cvEtudiant = cvEtudiant; return this; }
        public CandidatureResponseDTOBuilder offreStageId(Long offreStageId) { this.offreStageId = offreStageId; return this; }
        public CandidatureResponseDTOBuilder titreOffre(String titreOffre) { this.titreOffre = titreOffre; return this; }
        public CandidatureResponseDTOBuilder lieuOffre(String lieuOffre) { this.lieuOffre = lieuOffre; return this; }
        public CandidatureResponseDTOBuilder entrepriseId(Long entrepriseId) { this.entrepriseId = entrepriseId; return this; }
        public CandidatureResponseDTOBuilder raisonSocialeEntreprise(String raisonSocialeEntreprise) { this.raisonSocialeEntreprise = raisonSocialeEntreprise; return this; }

        public CandidatureResponseDTO build() {
            return new CandidatureResponseDTO(id, dateSoumission, lettreMotivation, statut, etudiantId, nomEtudiant, prenomEtudiant, emailEtudiant, matriculeEtudiant, ineEtudiant, filiereEtudiant, niveauEtudiant, telephoneEtudiant, cvEtudiant, offreStageId, titreOffre, lieuOffre, entrepriseId, raisonSocialeEntreprise);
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
    public Long getEtudiantId() { return etudiantId; }
    public void setEtudiantId(Long etudiantId) { this.etudiantId = etudiantId; }
    public String getNomEtudiant() { return nomEtudiant; }
    public void setNomEtudiant(String nomEtudiant) { this.nomEtudiant = nomEtudiant; }
    public String getPrenomEtudiant() { return prenomEtudiant; }
    public void setPrenomEtudiant(String prenomEtudiant) { this.prenomEtudiant = prenomEtudiant; }
    public String getEmailEtudiant() { return emailEtudiant; }
    public void setEmailEtudiant(String emailEtudiant) { this.emailEtudiant = emailEtudiant; }
    public String getMatriculeEtudiant() { return matriculeEtudiant; }
    public void setMatriculeEtudiant(String matriculeEtudiant) { this.matriculeEtudiant = matriculeEtudiant; }
    public String getIneEtudiant() { return ineEtudiant; }
    public void setIneEtudiant(String ineEtudiant) { this.ineEtudiant = ineEtudiant; }
    public String getFiliereEtudiant() { return filiereEtudiant; }
    public void setFiliereEtudiant(String filiereEtudiant) { this.filiereEtudiant = filiereEtudiant; }
    public String getNiveauEtudiant() { return niveauEtudiant; }
    public void setNiveauEtudiant(String niveauEtudiant) { this.niveauEtudiant = niveauEtudiant; }
    public String getTelephoneEtudiant() { return telephoneEtudiant; }
    public void setTelephoneEtudiant(String telephoneEtudiant) { this.telephoneEtudiant = telephoneEtudiant; }
    public String getCvEtudiant() { return cvEtudiant; }
    public void setCvEtudiant(String cvEtudiant) { this.cvEtudiant = cvEtudiant; }
    public Long getOffreStageId() { return offreStageId; }
    public void setOffreStageId(Long offreStageId) { this.offreStageId = offreStageId; }
    public String getTitreOffre() { return titreOffre; }
    public void setTitreOffre(String titreOffre) { this.titreOffre = titreOffre; }
    public String getLieuOffre() { return lieuOffre; }
    public void setLieuOffre(String lieuOffre) { this.lieuOffre = lieuOffre; }
    public Long getEntrepriseId() { return entrepriseId; }
    public void setEntrepriseId(Long entrepriseId) { this.entrepriseId = entrepriseId; }
    public String getRaisonSocialeEntreprise() { return raisonSocialeEntreprise; }
    public void setRaisonSocialeEntreprise(String raisonSocialeEntreprise) { this.raisonSocialeEntreprise = raisonSocialeEntreprise; }
}
