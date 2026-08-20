import { Component, OnInit, inject } from '@angular/core';
import { AdminService } from '../../../core/services/admin.service';
import { EntrepriseResponse, StatutValidation } from '../../../core/models/entreprise.model';
import { NotificationService } from '../../../core/services/notification.service';
import { PaginationComponent } from '../../../shared/components/pagination/pagination.component';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-gestion-entreprises',
  standalone: true,
  imports: [PaginationComponent, FormsModule],
  templateUrl: './gestion-entreprises.component.html',
  styleUrls: ['./gestion-entreprises.component.css']
})
export class GestionEntreprisesComponent implements OnInit {
  private adminService = inject(AdminService);
  private notificationService = inject(NotificationService);

  allEntreprises: EntrepriseResponse[] = [];
  filteredEntreprises: EntrepriseResponse[] = [];
  paginatedEntreprises: EntrepriseResponse[] = [];
  loading: boolean = true;

  // Filtres & Recherche
  searchTerm: string = '';
  selectedStatut: string = 'TOUS';

  // Pagination
  currentPage: number = 1;
  pageSize: number = 5;

  ngOnInit(): void {
    this.loadEntreprises();
  }

  loadEntreprises(): void {
    this.loading = true;
    this.adminService.getEntreprises().subscribe({
      next: (data) => {
        this.allEntreprises = data;
        this.applyFilters();
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }

  applyFilters(): void {
    let result = [...this.allEntreprises];

    if (this.searchTerm.trim()) {
      const term = this.searchTerm.toLowerCase().trim();
      result = result.filter(e => 
        (e.raisonSociale && e.raisonSociale.toLowerCase().includes(term)) ||
        (e.nomContact && e.nomContact.toLowerCase().includes(term)) ||
        (e.emailContact && e.emailContact.toLowerCase().includes(term)) ||
        (e.secteurActivite && e.secteurActivite.toLowerCase().includes(term))
      );
    }

    if (this.selectedStatut !== 'TOUS') {
      result = result.filter(e => e.statutValidation === this.selectedStatut);
    }

    this.filteredEntreprises = result;
    this.currentPage = 1;
    this.updatePaginated();
  }

  onPageChange(page: number): void {
    this.currentPage = page;
    this.updatePaginated();
  }

  private updatePaginated(): void {
    const start = (this.currentPage - 1) * this.pageSize;
    this.paginatedEntreprises = this.filteredEntreprises.slice(start, start + this.pageSize);
  }

  valider(entreprise: EntrepriseResponse, statut: StatutValidation): void {
    const actionLabel = statut === 'VALIDE' ? 'valider' : 'rejeter';
    if (!confirm(`Voulez-vous vraiment ${actionLabel} l'entreprise "${entreprise.raisonSociale}" ?`)) {
      return;
    }

    this.adminService.validerEntreprise(entreprise.id, statut).subscribe({
      next: () => {
        this.notificationService.showSuccess(`L'entreprise "${entreprise.raisonSociale}" a été ${statut === 'VALIDE' ? 'validée' : 'rejetée'}.`);
        this.loadEntreprises();
      }
    });
  }
}
