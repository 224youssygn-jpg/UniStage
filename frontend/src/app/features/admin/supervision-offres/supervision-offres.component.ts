import { Component, OnInit, inject } from '@angular/core';
import { DatePipe } from '@angular/common';
import { AdminService } from '../../../core/services/admin.service';
import { OffreStageResponse } from '../../../core/models/offre-stage.model';
import { NotificationService } from '../../../core/services/notification.service';
import { PaginationComponent } from '../../../shared/components/pagination/pagination.component';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-supervision-offres',
  standalone: true,
  imports: [DatePipe, PaginationComponent, FormsModule],
  templateUrl: './supervision-offres.component.html',
  styleUrls: ['./supervision-offres.component.css']
})
export class SupervisionOffresComponent implements OnInit {
  private adminService = inject(AdminService);
  private notificationService = inject(NotificationService);

  allOffres: OffreStageResponse[] = [];
  filteredOffres: OffreStageResponse[] = [];
  paginatedOffres: OffreStageResponse[] = [];
  loading: boolean = true;

  // Filtres & Recherche
  searchTerm: string = '';
  selectedStatut: string = 'TOUS';

  // Pagination
  currentPage: number = 1;
  pageSize: number = 6;

  ngOnInit(): void {
    this.loadOffres();
  }

  loadOffres(): void {
    this.loading = true;
    this.adminService.getOffresSupervision().subscribe({
      next: (data) => {
        this.allOffres = data;
        this.applyFilters();
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }

  applyFilters(): void {
    let result = [...this.allOffres];

    if (this.searchTerm.trim()) {
      const term = this.searchTerm.toLowerCase().trim();
      result = result.filter(o => 
        (o.titre && o.titre.toLowerCase().includes(term)) ||
        (o.raisonSociale && o.raisonSociale.toLowerCase().includes(term)) ||
        (o.description && o.description.toLowerCase().includes(term))
      );
    }

    if (this.selectedStatut !== 'TOUS') {
      result = result.filter(o => o.statut === this.selectedStatut);
    }

    this.filteredOffres = result;
    this.currentPage = 1;
    this.updatePaginated();
  }

  onPageChange(page: number): void {
    this.currentPage = page;
    this.updatePaginated();
  }

  private updatePaginated(): void {
    const start = (this.currentPage - 1) * this.pageSize;
    this.paginatedOffres = this.filteredOffres.slice(start, start + this.pageSize);
  }

  supprimer(offre: OffreStageResponse): void {
    if (confirm(`Modération Admin : Voulez-vous vraiment supprimer l'offre "${offre.titre}" de ${offre.raisonSociale} ?`)) {
      this.adminService.supprimerOffre(offre.id).subscribe({
        next: () => {
          this.notificationService.showSuccess(`L'offre "${offre.titre}" a été modérée et supprimée.`);
          this.loadOffres();
        }
      });
    }
  }
}
