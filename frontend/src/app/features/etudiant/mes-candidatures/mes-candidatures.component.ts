import { Component, OnInit, inject } from '@angular/core';
import { DatePipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { CandidatureService } from '../../../core/services/candidature.service';
import { AuthService } from '../../../core/services/auth.service';
import { PdfExportService } from '../../../core/services/pdf-export.service';
import { EtudiantService } from '../../../core/services/etudiant.service';
import { NotificationService } from '../../../core/services/notification.service';
import { CandidatureResponse } from '../../../core/models/candidature.model';
import { CandidatureTimelineComponent } from '../../../shared/components/candidature-timeline/candidature-timeline.component';

@Component({
  selector: 'app-mes-candidatures',
  standalone: true,
  imports: [DatePipe, RouterLink, CandidatureTimelineComponent],
  templateUrl: './mes-candidatures.component.html',
  styleUrls: ['./mes-candidatures.component.css']
})
export class MesCandidaturesComponent implements OnInit {
  private candidatureService = inject(CandidatureService);
  authService = inject(AuthService);
  private pdfExportService = inject(PdfExportService);
  private etudiantService = inject(EtudiantService);
  private notificationService = inject(NotificationService);

  candidatures: CandidatureResponse[] = [];
  loading: boolean = true;
  uploadingCv: boolean = false;
  selectedFileName?: string;

  ngOnInit(): void {
    this.loadCandidatures();
  }

  loadCandidatures(): void {
    this.loading = true;
    this.candidatureService.getMesCandidatures().subscribe({
      next: (data) => {
        this.candidatures = data;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }

  onCvSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    if (input.files && input.files.length > 0) {
      const file = input.files[0];
      if (file.type !== 'application/pdf' && !file.name.toLowerCase().endsWith('.pdf')) {
        this.notificationService.showError('Seuls les fichiers PDF sont acceptés pour votre CV.');
        return;
      }
      if (file.size > 5 * 1024 * 1024) {
        this.notificationService.showError('La taille du fichier PDF ne doit pas dépasser 5 Mo.');
        return;
      }

      this.selectedFileName = file.name;
      this.uploadingCv = true;
      this.etudiantService.uploadCv(file).subscribe({
        next: (res) => {
          this.uploadingCv = false;
          this.notificationService.showSuccess(res.message);
        },
        error: () => {
          this.uploadingCv = false;
        }
      });
    }
  }

  downloadCandidaturePDF(candidature: CandidatureResponse): void {
    this.pdfExportService.exportCandidaturePDF(candidature);
  }

  downloadProfilPDF(): void {
    this.pdfExportService.exportProfilEtudiantPDF(this.authService.currentUser(), this.candidatures);
  }
}
