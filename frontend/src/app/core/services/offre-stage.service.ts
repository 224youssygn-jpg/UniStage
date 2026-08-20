import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { OffreStageRequest, OffreStageResponse } from '../models/offre-stage.model';

@Injectable({
  providedIn: 'root'
})
export class OffreStageService {
  private apiUrl = 'http://localhost:8081/api/offres';

  constructor(private http: HttpClient) {}

  getOffresOuvertes(): Observable<OffreStageResponse[]> {
    return this.http.get<OffreStageResponse[]>(this.apiUrl);
  }

  getMesOffres(): Observable<OffreStageResponse[]> {
    return this.http.get<OffreStageResponse[]>(`${this.apiUrl}/mes-offres`);
  }

  getOffreById(id: number): Observable<OffreStageResponse> {
    return this.http.get<OffreStageResponse>(`${this.apiUrl}/${id}`);
  }

  createOffre(request: OffreStageRequest): Observable<OffreStageResponse> {
    return this.http.post<OffreStageResponse>(this.apiUrl, request);
  }

  updateOffre(id: number, request: OffreStageRequest): Observable<OffreStageResponse> {
    return this.http.put<OffreStageResponse>(`${this.apiUrl}/${id}`, request);
  }

  deleteOffre(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
