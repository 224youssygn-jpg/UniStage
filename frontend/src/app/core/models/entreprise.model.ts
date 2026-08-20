export type StatutValidation = 'EN_ATTENTE' | 'VALIDE' | 'REJETE';

export interface EntrepriseResponse {
  id: number;
  raisonSociale: string;
  secteurActivite?: string;
  adresse?: string;
  siteWeb?: string;
  statutValidation: StatutValidation;
  utilisateurId?: number;
  nomContact?: string;
  prenomContact?: string;
  emailContact?: string;
}
