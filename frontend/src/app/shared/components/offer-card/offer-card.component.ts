import { Component, Input, Output, EventEmitter, inject } from '@angular/core';
import { OffreStageResponse } from '../../../core/models/offre-stage.model';
import { DatePipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';
import { CandidatureService } from '../../../core/services/candidature.service';
import { EtudiantService } from '../../../core/services/etudiant.service';
import { NotificationService } from '../../../core/services/notification.service';
import { FavoriService } from '../../../core/services/favori.service';

@Component({
  selector: 'app-offer-card',
  standalone: true,
  imports: [DatePipe, FormsModule, RouterLink],
  templateUrl: './offer-card.component.html',
  styleUrls: ['./offer-card.component.css']
})
export class OfferCardComponent {
  @Input({ required: true }) offre!: OffreStageResponse;
  @Input() isFavori: boolean = false;
  @Output() delete = new EventEmitter<number>();
  @Output() favoriChanged = new EventEmitter<number>();

  authService = inject(AuthService);
  private candidatureService = inject(CandidatureService);
  private etudiantService = inject(EtudiantService);
  private notificationService = inject(NotificationService);
  private favoriService = inject(FavoriService);

  showApplyModal: boolean = false;
  lettreMotivation: string = '';
  submitting: boolean = false;
  uploadingCvModal: boolean = false;
  studentCvUrl: string | null = null;
  uploadedCvName: string | null = null;

  get competencesList(): string[] {
    if (!this.offre.competencesRequises) return [];
    return this.offre.competencesRequises.split(',').map(c => c.trim()).filter(Boolean);
  }

  get matchScore(): number {
    const user = this.authService.currentUser();
    if (!user || user.role !== 'ETUDIANT') return 0;
    if (this.competencesList.length === 0) return 75;

    const userProfileText = `${user.nom} ${user.prenom} Informatique Développeur Web Java Angular HTML CSS`.toLowerCase();
    let matches = 0;
    this.competencesList.forEach(comp => {
      if (userProfileText.includes(comp.toLowerCase())) {
        matches++;
      }
    });

    const score = Math.round((matches / this.competencesList.length) * 100);
    return Math.max(score, 60);
  }

  canManage(): boolean {
    const user = this.authService.currentUser();
    if (!user) return false;
    if (user.role === 'ADMIN') return true;
    return user.role === 'ENTREPRISE' && user.specificProfileId === this.offre.entrepriseId;
  }

  toggleFavoriStatus(): void {
    if (!this.authService.isLoggedIn()) {
      this.notificationService.showWarning('Veuillez vous connecter en tant qu\'étudiant pour ajouter des offres en favoris.');
      return;
    }

    if (this.isFavori) {
      this.favoriService.supprimerFavori(this.offre.id).subscribe({
        next: () => {
          this.isFavori = false;
          this.favoriChanged.emit(this.offre.id);
          this.notificationService.showSuccess(`Offre "${this.offre.titre}" retirée de vos favoris.`);
        }
      });
    } else {
      this.favoriService.ajouterFavori(this.offre.id).subscribe({
        next: () => {
          this.isFavori = true;
          this.favoriChanged.emit(this.offre.id);
          this.notificationService.showSuccess(`Offre "${this.offre.titre}" ajoutée à vos favoris ! ❤️`);
        }
      });
    }
  }

  onDelete(): void {
    if (confirm(`Voulez-vous vraiment supprimer l'offre "${this.offre.titre}" ?`)) {
      this.delete.emit(this.offre.id);
    }
  }

  openApplyModal(): void {
    this.showApplyModal = true;
    this.lettreMotivation = '';
    this.uploadedCvName = null;

    // Charger les infos profil de l'étudiant pour récupérer l'état du CV
    const user = this.authService.currentUser();
    if (user && user.role === 'ETUDIANT') {
      this.etudiantService.getMonProfil().subscribe({
        next: (profil) => {
          this.studentCvUrl = profil.cvUrl || null;
        },
        error: () => {
          this.studentCvUrl = null;
        }
      });
    }
  }

  closeApplyModal(): void {
    this.showApplyModal = false;
  }

  onModalCvSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    if (input.files && input.files.length > 0) {
      const file = input.files[0];
      if (file.type !== 'application/pdf' && !file.name.toLowerCase().endsWith('.pdf')) {
        this.notificationService.showError('Seuls les fichiers PDF sont autorisés pour votre CV.');
        return;
      }
      if (file.size > 5 * 1024 * 1024) {
        this.notificationService.showError('La taille du CV ne doit pas dépasser 5 Mo.');
        return;
      }

      this.uploadingCvModal = true;
      this.etudiantService.uploadCv(file).subscribe({
        next: (res) => {
          this.uploadingCvModal = false;
          this.studentCvUrl = res.cvUrl;
          this.uploadedCvName = file.name;
          this.notificationService.showSuccess('CV PDF téléversé et associé à votre profil avec succès !');
        },
        error: (err: any) => {
          this.uploadingCvModal = false;
          const msg = err.error?.message || 'Erreur lors de l\'envoi du CV.';
          this.notificationService.showError(msg);
        }
      });
    }
  }

  submitCandidature(): void {
    if (!this.studentCvUrl) {
      this.notificationService.showError('Vous devez d\'abord joindre un CV au format PDF pour postuler.');
      return;
    }

    if (!this.lettreMotivation.trim()) {
      this.notificationService.showError('Vous devez rédiger une lettre de motivation pour postuler.');
      return;
    }

    this.submitting = true;
    this.candidatureService.postuler({
      offreStageId: this.offre.id,
      lettreMotivation: this.lettreMotivation.trim()
    }).subscribe({
      next: () => {
        this.submitting = false;
        this.closeApplyModal();
        this.notificationService.showSuccess(`Votre candidature à l'offre "${this.offre.titre}" a été soumise avec succès !`);
      },
      error: (err: any) => {
        this.submitting = false;
        const msg = err.error?.message || err.error || 'Impossible de soumettre la candidature.';
        this.notificationService.showError(msg);
      }
    });
  }
}
