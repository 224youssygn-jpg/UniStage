import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class EtudiantService {
  private apiUrl = 'http://localhost:8081/api/etudiants';

  constructor(private http: HttpClient) {}

  getMonProfil(): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/me`);
  }

  uploadCv(file: File): Observable<{ cvUrl: string, message: string }> {
    const formData = new FormData();
    formData.append('file', file);
    return this.http.post<{ cvUrl: string, message: string }>(`${this.apiUrl}/cv`, formData);
  }
}
