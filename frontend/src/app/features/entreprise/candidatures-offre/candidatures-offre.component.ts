import { Component, OnInit, inject } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { DatePipe } from '@angular/common';
import { CandidatureService } from '../../../core/services/candidature.service';
import { OffreStageService } from '../../../core/services/offre-stage.service';
import { CandidatureResponse, StatutCandidature } from '../../../core/models/candidature.model';
import { OffreStageResponse } from '../../../core/models/offre-stage.model';
import { NotificationService } from '../../../core/services/notification.service';

@Component({
  selector: 'app-candidatures-offre',
  standalone: true,
  imports: [DatePipe, RouterLink],
  templateUrl: './candidatures-offre.component.html',
  styleUrls: ['./candidatures-offre.component.css']
})
export class CandidaturesOffreComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private candidatureService = inject(CandidatureService);
  private offreService = inject(OffreStageService);
  private notificationService = inject(NotificationService);

  offreId!: number;
  offre?: OffreStageResponse;
  candidatures: CandidatureResponse[] = [];
  loading: boolean = true;

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.offreId = +idParam;
      this.loadData();
    }
  }

  loadData(): void {
    this.loading = true;
    this.offreService.getOffreById(this.offreId).subscribe({
      next: (offreData) => {
        this.offre = offreData;
      }
    });

    this.candidatureService.getCandidaturesParOffre(this.offreId).subscribe({
      next: (candidaturesData) => {
        this.candidatures = candidaturesData;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }

  changerStatut(candidature: CandidatureResponse, nouveauStatut: StatutCandidature): void {
    this.changeStatut(candidature.id, nouveauStatut);
  }

  changeStatut(candidatureId: number, nouveauStatut: StatutCandidature): void {
    const actionLabel = nouveauStatut === 'ACCEPTEE' ? 'accepter' : 'rejeter';
    if (!confirm(`Voulez-vous vraiment ${actionLabel} cette candidature ?`)) {
      return;
    }

    this.candidatureService.updateStatut(candidatureId, nouveauStatut).subscribe({
      next: (updated) => {
        this.notificationService.showSuccess(`Statut mis à jour : candidature ${nouveauStatut === 'ACCEPTEE' ? 'Acceptée' : 'Rejetée'}`);
        this.loadData();
      }
    });
  }
}
