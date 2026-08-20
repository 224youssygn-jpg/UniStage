import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { NotificationItem } from '../models/notification.model';

@Injectable({
  providedIn: 'root'
})
export class NotificationInAppService {
  private apiUrl = 'http://localhost:8081/api/notifications';

  constructor(private http: HttpClient) {}

  getMesNotifications(): Observable<NotificationItem[]> {
    return this.http.get<NotificationItem[]>(this.apiUrl);
  }

  getUnreadCount(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/non-lues/count`);
  }

  marquerCommeLue(id: number): Observable<void> {
    return this.http.patch<void>(`${this.apiUrl}/${id}/lire`, {});
  }

  marquerToutCommeLu(): Observable<void> {
    return this.http.patch<void>(`${this.apiUrl}/tout-lire`, {});
  }
}
