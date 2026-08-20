import { Component, inject } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { OffreStageService } from '../../../core/services/offre-stage.service';

@Component({
  selector: 'app-creer-offre',
  standalone: true,
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './creer-offre.component.html',
  styleUrls: ['./creer-offre.component.css']
})
export class CreerOffreComponent {
  private fb = inject(FormBuilder);
  private offreService = inject(OffreStageService);
  private router = inject(Router);

  offreForm: FormGroup = this.fb.group({
    titre: ['', Validators.required],
    description: ['', Validators.required],
    competencesRequises: [''],
    dateDebut: [''],
    dateFin: [''],
    lieu: ['Labé']
  });

  loading: boolean = false;
  errorMessage: string = '';

  onSubmit(): void {
    if (this.offreForm.invalid) {
      this.offreForm.markAllAsTouched();
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    this.offreService.createOffre(this.offreForm.value).subscribe({
      next: () => {
        this.loading = false;
        this.router.navigate(['/']);
      },
      error: (err: any) => {
        this.loading = false;
        this.errorMessage = 'Erreur lors de la création de l\'offre. Assurez-vous d\'être connecté avec un compte entreprise validé.';
      }
    });
  }
}
