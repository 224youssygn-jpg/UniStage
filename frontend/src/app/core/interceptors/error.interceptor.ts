import { HttpInterceptorFn, HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { catchError, throwError } from 'rxjs';
import { NotificationService } from '../services/notification.service';
import { Router } from '@angular/router';

export const errorInterceptor: HttpInterceptorFn = (req, next) => {
  const notificationService = inject(NotificationService);
  const router = inject(Router);

  return next(req).pipe(
    catchError((error: HttpErrorResponse) => {
      // Ignorer les statuts de succès HTTP (2xx)
      if (error.status >= 200 && error.status < 300) {
        return throwError(() => error);
      }

      let errorMessage = 'Une erreur inattendue est survenue.';

      if (error.error && typeof error.error === 'object' && error.error.message) {
        errorMessage = error.error.message;
      } else if (typeof error.error === 'string') {
        errorMessage = error.error;
      }

      switch (error.status) {
        case 401:
          notificationService.showError(`Authentification requise : ${errorMessage}`);
          router.navigate(['/auth/login']);
          break;
        case 403:
          notificationService.showError(`Accès refusé (403) : ${errorMessage}`);
          break;
        case 404:
          notificationService.showError(`Ressource non trouvée (404) : ${errorMessage}`);
          break;
        case 400:
          notificationService.showError(`Erreur de saisie : ${errorMessage}`);
          break;
        case 500:
          notificationService.showError(`Erreur serveur (500) : ${errorMessage}`);
          break;
        default:
          if (error.status === 0) {
            notificationService.showError('Impossible de contacter le serveur backend. Vérifiez votre connexion.');
          } else {
            notificationService.showError(`Erreur ${error.status} : ${errorMessage}`);
          }
          break;
      }

      return throwError(() => error);
    })
  );
};
