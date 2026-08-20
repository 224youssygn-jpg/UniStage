import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CandidatureRequest, CandidatureResponse, StatutCandidature } from '../models/candidature.model';

@Injectable({
  providedIn: 'root'
})
export class CandidatureService {
  private apiUrl = 'http://localhost:8081/api';

  constructor(private http: HttpClient) {}

  postuler(request: CandidatureRequest): Observable<CandidatureResponse> {
    return this.http.post<CandidatureResponse>(`${this.apiUrl}/candidatures`, request);
  }

  getMesCandidatures(): Observable<CandidatureResponse[]> {
    return this.http.get<CandidatureResponse[]>(`${this.apiUrl}/candidatures/mes-candidatures`);
  }

  getCandidaturesEntreprise(): Observable<CandidatureResponse[]> {
    return this.http.get<CandidatureResponse[]>(`${this.apiUrl}/candidatures/entreprise`);
  }

  getCandidaturesParOffre(offreId: number): Observable<CandidatureResponse[]> {
    return this.http.get<CandidatureResponse[]>(`${this.apiUrl}/offres/${offreId}/candidatures`);
  }

  updateStatut(candidatureId: number, statut: StatutCandidature): Observable<CandidatureResponse> {
    return this.http.patch<CandidatureResponse>(`${this.apiUrl}/candidatures/${candidatureId}/statut`, { statut });
  }
}
