export type StatutOffre = 'OUVERTE' | 'FERMEE';

export interface OffreStageRequest {
  titre: string;
  description: string;
  competencesRequises?: string;
  dateDebut?: string;
  dateFin?: string;
  lieu?: string;
  statut?: StatutOffre;
}

export interface OffreStageResponse {
  id: number;
  titre: string;
  description: string;
  competencesRequises?: string;
  dateDebut?: string;
  dateFin?: string;
  lieu?: string;
  statut: StatutOffre;
  entrepriseId?: number;
  raisonSociale?: string;
  secteurActivite?: string;
  adresseEntreprise?: string;
  siteWebEntreprise?: string;
}
