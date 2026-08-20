import { Injectable, signal } from '@angular/core';

export interface NotificationMessage {
  id: number;
  type: 'success' | 'danger' | 'warning' | 'info';
  text: string;
}

@Injectable({
  providedIn: 'root'
})
export class NotificationService {
  notifications = signal<NotificationMessage[]>([]);
  private nextId = 1;

  show(text: string, type: 'success' | 'danger' | 'warning' | 'info' = 'info', duration: number = 4000): void {
    const id = this.nextId++;
    const message: NotificationMessage = { id, type, text };
    
    this.notifications.update(current => [...current, message]);

    setTimeout(() => {
      this.remove(id);
    }, duration);
  }

  showSuccess(text: string): void {
    this.show(text, 'success');
  }

  showError(text: string): void {
    this.show(text, 'danger', 5000);
  }

  showWarning(text: string): void {
    this.show(text, 'warning');
  }

  remove(id: number): void {
    this.notifications.update(current => current.filter(n => n.id !== id));
  }
}
