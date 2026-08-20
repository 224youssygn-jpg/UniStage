import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { EntrepriseResponse, StatutValidation } from '../models/entreprise.model';
import { OffreStageResponse } from '../models/offre-stage.model';

export interface Statistiques {
  totalEntreprises: number;
  entreprisesValidees: number;
  entreprisesEnAttente: number;
  entreprisesRejetees: number;
  totalOffres: number;
  offresOuvertes: number;
  offresFermees: number;
  totalCandidatures: number;
  candidaturesEnAttente: number;
  candidaturesAcceptees: number;
  candidaturesRejetees: number;
}

@Injectable({
  providedIn: 'root'
})
export class AdminService {
  private apiUrl = 'http://localhost:8081/api/admin';

  constructor(private http: HttpClient) {}

  getStatistiques(): Observable<Statistiques> {
    return this.http.get<Statistiques>(`${this.apiUrl}/statistiques`);
  }

  getEntreprises(): Observable<EntrepriseResponse[]> {
    return this.http.get<EntrepriseResponse[]>(`${this.apiUrl}/entreprises`);
  }

  validerEntreprise(id: number, statutValidation: StatutValidation): Observable<EntrepriseResponse> {
    return this.http.patch<EntrepriseResponse>(`${this.apiUrl}/entreprises/${id}/valider`, { statutValidation });
  }

  getOffresSupervision(): Observable<OffreStageResponse[]> {
    return this.http.get<OffreStageResponse[]>(`${this.apiUrl}/offres`);
  }

  supprimerOffre(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/offres/${id}`);
  }
}
