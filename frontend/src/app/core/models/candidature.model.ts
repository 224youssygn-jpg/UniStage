export type StatutCandidature = 'EN_ATTENTE' | 'ACCEPTEE' | 'REJETEE';

export interface CandidatureRequest {
  offreStageId: number;
  lettreMotivation?: string;
}

export interface CandidatureResponse {
  id: number;
  dateSoumission: string;
  lettreMotivation?: string;
  statut: StatutCandidature;
  
  etudiantId: number;
  nomEtudiant?: string;
  prenomEtudiant?: string;
  emailEtudiant?: string;
  matriculeEtudiant?: string;
  ineEtudiant?: string;
  filiereEtudiant?: string;
  niveauEtudiant?: string;
  telephoneEtudiant?: string;
  cvEtudiant?: string;

  offreStageId: number;
  titreOffre?: string;
  lieuOffre?: string;
  entrepriseId?: number;
  raisonSocialeEntreprise?: string;
}

export interface StatutUpdateRequest {
  statut: StatutCandidature;
}
