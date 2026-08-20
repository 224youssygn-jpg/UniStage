import { Component, OnInit, inject } from '@angular/core';
import { DatePipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { OffreStageService } from '../../../core/services/offre-stage.service';
import { OffreStageResponse } from '../../../core/models/offre-stage.model';

@Component({
  selector: 'app-mes-offres',
  standalone: true,
  imports: [DatePipe, RouterLink],
  templateUrl: './mes-offres.component.html',
  styleUrls: ['./mes-offres.component.css']
})
export class MesOffresComponent implements OnInit {
  private offreService = inject(OffreStageService);

  offres: OffreStageResponse[] = [];
  loading: boolean = true;

  ngOnInit(): void {
    this.loadOffres();
  }

  loadOffres(): void {
    this.loading = true;
    // Récupération stricte et sécurisée des offres de l'entreprise connectée via l'endpoint /api/offres/mes-offres
    this.offreService.getMesOffres().subscribe({
      next: (data) => {
        this.offres = data;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }

  onDelete(id: number): void {
    if (confirm('Êtes-vous sûr de vouloir supprimer cette offre ?')) {
      this.offreService.deleteOffre(id).subscribe({
        next: () => this.loadOffres()
      });
    }
  }
}
