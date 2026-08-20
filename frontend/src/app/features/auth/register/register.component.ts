import { Component, inject } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';
import { NotificationService } from '../../../core/services/notification.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent {
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);
  private notificationService = inject(NotificationService);
  private router = inject(Router);

  activeTab: 'ETUDIANT' | 'ENTREPRISE' = 'ETUDIANT';
  loading: boolean = false;
  errorMessage: string = '';
  successMessage: string = '';

  etudiantForm: FormGroup = this.fb.group({
    nom: ['', Validators.required],
    prenom: ['', Validators.required],
    email: ['', [Validators.required, Validators.email]],
    motDePasse: ['', [Validators.required, Validators.minLength(6)]],
    matricule: ['', Validators.required],
    ine: [''],
    filiere: ['Informatique'],
    niveau: ['Licence 3'],
    telephone: [''],
    cv: ['']
  });

  entrepriseForm: FormGroup = this.fb.group({
    nom: ['', Validators.required],
    prenom: ['', Validators.required],
    email: ['', [Validators.required, Validators.email]],
    motDePasse: ['', [Validators.required, Validators.minLength(6)]],
    raisonSociale: ['', Validators.required],
    secteurActivite: [''],
    adresse: [''],
    siteWeb: ['']
  });

  switchTab(tab: 'ETUDIANT' | 'ENTREPRISE'): void {
    this.activeTab = tab;
    this.errorMessage = '';
    this.successMessage = '';
  }

  onSubmitEtudiant(): void {
    if (this.etudiantForm.invalid) {
      this.etudiantForm.markAllAsTouched();
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    this.authService.registerEtudiant(this.etudiantForm.value).subscribe({
      next: (res: any) => {
        this.loading = false;
        const msg = res?.message || 'Compte étudiant créé avec succès !';
        this.successMessage = `${msg} Redirection vers la page de connexion...`;
        this.notificationService.showSuccess(msg);
        setTimeout(() => this.router.navigate(['/auth/login']), 2000);
      },
      error: (err: any) => {
        this.loading = false;
        this.errorMessage = err.error?.message || err.error || 'Erreur lors de l\'inscription de l\'étudiant.';
      }
    });
  }

  onSubmitEntreprise(): void {
    if (this.entrepriseForm.invalid) {
      this.entrepriseForm.markAllAsTouched();
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    this.authService.registerEntreprise(this.entrepriseForm.value).subscribe({
      next: (res: any) => {
        this.loading = false;
        const msg = res?.message || 'Compte entreprise créé avec succès (en attente de validation) !';
        this.successMessage = `${msg} Redirection vers la page de connexion...`;
        this.notificationService.showSuccess(msg);
        setTimeout(() => this.router.navigate(['/auth/login']), 2000);
      },
      error: (err: any) => {
        this.loading = false;
        this.errorMessage = err.error?.message || err.error || 'Erreur lors de l\'inscription de l\'entreprise.';
      }
    });
  }
}
