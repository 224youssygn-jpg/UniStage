import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { OffreStageResponse } from '../models/offre-stage.model';

@Injectable({
  providedIn: 'root'
})
export class FavoriService {
  private apiUrl = 'http://localhost:8081/api/favoris';

  constructor(private http: HttpClient) {}

  getMesFavoris(): Observable<OffreStageResponse[]> {
    return this.http.get<OffreStageResponse[]>(this.apiUrl);
  }

  getMesFavorisIds(): Observable<number[]> {
    return this.http.get<number[]>(`${this.apiUrl}/ids`);
  }

  ajouterFavori(offreId: number): Observable<void> {
    return this.http.post<void>(`${this.apiUrl}/${offreId}`, {});
  }

  supprimerFavori(offreId: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${offreId}`);
  }
}
