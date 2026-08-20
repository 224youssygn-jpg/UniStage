package com.unistage.dto;

public class StatistiquesDTO {

    private long totalEntreprises;
    private long entreprisesValidees;
    private long entreprisesEnAttente;
    private long entreprisesRejetees;

    private long totalOffres;
    private long offresOuvertes;
    private long offresFermees;

    private long totalCandidatures;
    private long candidaturesEnAttente;
    private long candidaturesAcceptees;
    private long candidaturesRejetees;

    public StatistiquesDTO() {}

    public StatistiquesDTO(long totalEntreprises, long entreprisesValidees, long entreprisesEnAttente, long entreprisesRejetees, long totalOffres, long offresOuvertes, long offresFermees, long totalCandidatures, long candidaturesEnAttente, long candidaturesAcceptees, long candidaturesRejetees) {
        this.totalEntreprises = totalEntreprises;
        this.entreprisesValidees = entreprisesValidees;
        this.entreprisesEnAttente = entreprisesEnAttente;
        this.entreprisesRejetees = entreprisesRejetees;
        this.totalOffres = totalOffres;
        this.offresOuvertes = offresOuvertes;
        this.offresFermees = offresFermees;
        this.totalCandidatures = totalCandidatures;
        this.candidaturesEnAttente = candidaturesEnAttente;
        this.candidaturesAcceptees = candidaturesAcceptees;
        this.candidaturesRejetees = candidaturesRejetees;
    }

    public static StatistiquesDTOBuilder builder() {
        return new StatistiquesDTOBuilder();
    }

    public static class StatistiquesDTOBuilder {
        private long totalEntreprises;
        private long entreprisesValidees;
        private long entreprisesEnAttente;
        private long entreprisesRejetees;
        private long totalOffres;
        private long offresOuvertes;
        private long offresFermees;
        private long totalCandidatures;
        private long candidaturesEnAttente;
        private long candidaturesAcceptees;
        private long candidaturesRejetees;

        public StatistiquesDTOBuilder totalEntreprises(long totalEntreprises) { this.totalEntreprises = totalEntreprises; return this; }
        public StatistiquesDTOBuilder entreprisesValidees(long entreprisesValidees) { this.entreprisesValidees = entreprisesValidees; return this; }
        public StatistiquesDTOBuilder entreprisesEnAttente(long entreprisesEnAttente) { this.entreprisesEnAttente = entreprisesEnAttente; return this; }
        public StatistiquesDTOBuilder entreprisesRejetees(long entreprisesRejetees) { this.entreprisesRejetees = entreprisesRejetees; return this; }
        public StatistiquesDTOBuilder totalOffres(long totalOffres) { this.totalOffres = totalOffres; return this; }
        public StatistiquesDTOBuilder offresOuvertes(long offresOuvertes) { this.offresOuvertes = offresOuvertes; return this; }
        public StatistiquesDTOBuilder offresFermees(long offresFermees) { this.offresFermees = offresFermees; return this; }
        public StatistiquesDTOBuilder totalCandidatures(long totalCandidatures) { this.totalCandidatures = totalCandidatures; return this; }
        public StatistiquesDTOBuilder candidaturesEnAttente(long candidaturesEnAttente) { this.candidaturesEnAttente = candidaturesEnAttente; return this; }
        public StatistiquesDTOBuilder candidaturesAcceptees(long candidaturesAcceptees) { this.candidaturesAcceptees = candidaturesAcceptees; return this; }
        public StatistiquesDTOBuilder candidaturesRejetees(long candidaturesRejetees) { this.candidaturesRejetees = candidaturesRejetees; return this; }

        public StatistiquesDTO build() {
            return new StatistiquesDTO(totalEntreprises, entreprisesValidees, entreprisesEnAttente, entreprisesRejetees, totalOffres, offresOuvertes, offresFermees, totalCandidatures, candidaturesEnAttente, candidaturesAcceptees, candidaturesRejetees);
        }
    }

    public long getTotalEntreprises() { return totalEntreprises; }
    public void setTotalEntreprises(long totalEntreprises) { this.totalEntreprises = totalEntreprises; }
    public long getEntreprisesValidees() { return entreprisesValidees; }
    public void setEntreprisesValidees(long entreprisesValidees) { this.entreprisesValidees = entreprisesValidees; }
    public long getEntreprisesEnAttente() { return entreprisesEnAttente; }
    public void setEntreprisesEnAttente(long entreprisesEnAttente) { this.entreprisesEnAttente = entreprisesEnAttente; }
    public long getEntreprisesRejetees() { return entreprisesRejetees; }
    public void setEntreprisesRejetees(long entreprisesRejetees) { this.entreprisesRejetees = entreprisesRejetees; }
    public long getTotalOffres() { return totalOffres; }
    public void setTotalOffres(long totalOffres) { this.totalOffres = totalOffres; }
    public long getOffresOuvertes() { return offresOuvertes; }
    public void setOffresOuvertes(long offresOuvertes) { this.offresOuvertes = offresOuvertes; }
    public long getOffresFermees() { return offresFermees; }
    public void setOffresFermees(long offresFermees) { this.offresFermees = offresFermees; }
    public long getTotalCandidatures() { return totalCandidatures; }
    public void setTotalCandidatures(long totalCandidatures) { this.totalCandidatures = totalCandidatures; }
    public long getCandidaturesEnAttente() { return candidaturesEnAttente; }
    public void setCandidaturesEnAttente(long candidaturesEnAttente) { this.candidaturesEnAttente = candidaturesEnAttente; }
    public long getCandidaturesAcceptees() { return candidaturesAcceptees; }
    public void setCandidaturesAcceptees(long candidaturesAcceptees) { this.candidaturesAcceptees = candidaturesAcceptees; }
    public long getCandidaturesRejetees() { return candidaturesRejetees; }
    public void setCandidaturesRejetees(long candidaturesRejetees) { this.candidaturesRejetees = candidaturesRejetees; }
}
