import { Component, OnInit, inject } from '@angular/core';
import { OffreStageService } from '../../../core/services/offre-stage.service';
import { OffreStageResponse } from '../../../core/models/offre-stage.model';
import { OfferCardComponent } from '../../../shared/components/offer-card/offer-card.component';
import { PaginationComponent } from '../../../shared/components/pagination/pagination.component';
import { FavoriService } from '../../../core/services/favori.service';
import { AuthService } from '../../../core/services/auth.service';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [OfferCardComponent, PaginationComponent, FormsModule],
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent implements OnInit {
  private offreService = inject(OffreStageService);
  private favoriService = inject(FavoriService);
  authService = inject(AuthService);

  allOffres: OffreStageResponse[] = [];
  filteredOffres: OffreStageResponse[] = [];
  paginatedOffres: OffreStageResponse[] = [];
  favoriIds: number[] = [];
  loading: boolean = true;

  // Filtres & Recherche Avancée
  searchTerm: string = '';
  selectedSecteur: string = 'TOUS';
  selectedLieu: string = 'TOUS';
  sortBy: 'recent' | 'titre' | 'entreprise' = 'recent';

  // Pagination
  currentPage: number = 1;
  pageSize: number = 6;

  ngOnInit(): void {
    this.loadData();
  }

  loadData(): void {
    this.loading = true;
    this.offreService.getOffresOuvertes().subscribe({
      next: (data) => {
        this.allOffres = data;
        this.applyFilters();
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });

    const user = this.authService.currentUser();
    if (user && user.role === 'ETUDIANT') {
      this.favoriService.getMesFavorisIds().subscribe({
        next: (ids) => {
          this.favoriIds = ids;
        }
      });
    }
  }

  applyFilters(): void {
    let result = [...this.allOffres];

    if (this.searchTerm.trim()) {
      const term = this.searchTerm.toLowerCase().trim();
      result = result.filter(o => 
        (o.titre && o.titre.toLowerCase().includes(term)) ||
        (o.raisonSociale && o.raisonSociale.toLowerCase().includes(term)) ||
        (o.description && o.description.toLowerCase().includes(term)) ||
        (o.competencesRequises && o.competencesRequises.toLowerCase().includes(term))
      );
    }

    if (this.selectedSecteur !== 'TOUS') {
      result = result.filter(o => o.secteurActivite === this.selectedSecteur);
    }

    if (this.selectedLieu !== 'TOUS') {
      result = result.filter(o => o.lieu === this.selectedLieu);
    }

    if (this.sortBy === 'recent') {
      result.sort((a, b) => b.id - a.id);
    } else if (this.sortBy === 'titre') {
      result.sort((a, b) => a.titre.localeCompare(b.titre));
    } else if (this.sortBy === 'entreprise') {
      result.sort((a, b) => (a.raisonSociale || '').localeCompare(b.raisonSociale || ''));
    }

    this.filteredOffres = result;
    this.currentPage = 1;
    this.updatePaginatedOffres();
  }

  clearFilter(type: 'search' | 'secteur' | 'lieu'): void {
    if (type === 'search') this.searchTerm = '';
    if (type === 'secteur') this.selectedSecteur = 'TOUS';
    if (type === 'lieu') this.selectedLieu = 'TOUS';
    this.applyFilters();
  }

  isOfferFavori(offreId: number): boolean {
    return this.favoriIds.includes(offreId);
  }

  onFavoriChanged(offreId: number): void {
    if (this.favoriIds.includes(offreId)) {
      this.favoriIds = this.favoriIds.filter(id => id !== offreId);
    } else {
      this.favoriIds.push(offreId);
    }
  }

  onPageChange(page: number): void {
    this.currentPage = page;
    this.updatePaginatedOffres();
  }

  private updatePaginatedOffres(): void {
    const startIndex = (this.currentPage - 1) * this.pageSize;
    this.paginatedOffres = this.filteredOffres.slice(startIndex, startIndex + this.pageSize);
  }

  get secteursList(): string[] {
    const secteurs = this.allOffres.map(o => o.secteurActivite).filter((s): s is string => !!s && s.trim() !== '');
    return Array.from(new Set(secteurs));
  }

  get lieuxList(): string[] {
    const lieux = this.allOffres.map(o => o.lieu).filter((l): l is string => !!l && l.trim() !== '');
    return Array.from(new Set(lieux));
  }

  onDeleteOffre(id: number): void {
    this.offreService.deleteOffre(id).subscribe({
      next: () => this.loadData()
    });
  }
}
