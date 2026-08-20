export type Role = 'ETUDIANT' | 'ENTREPRISE' | 'ADMIN';

export interface AuthRequest {
  email: string;
  motDePasse: string;
}

export interface AuthResponse {
  token: string;
  tokenType: string;
  id: number;
  email: string;
  nom: string;
  prenom: string;
  role: Role;
  specificProfileId?: number;
}

export interface RegisterEtudiantRequest {
  nom: string;
  prenom: string;
  email: string;
  motDePasse: string;
  matricule: string;
  ine?: string;
  filiere?: string;
  niveau?: string;
  telephone?: string;
  cv?: string;
}

export interface RegisterEntrepriseRequest {
  nom: string;
  prenom: string;
  email: string;
  motDePasse: string;
  raisonSociale: string;
  secteurActivite?: string;
  adresse?: string;
  siteWeb?: string;
}
