import { Component, OnInit, inject } from '@angular/core';
import { FavoriService } from '../../../core/services/favori.service';
import { OffreStageResponse } from '../../../core/models/offre-stage.model';
import { OfferCardComponent } from '../../../shared/components/offer-card/offer-card.component';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-mes-favoris',
  standalone: true,
  imports: [OfferCardComponent, RouterLink],
  templateUrl: './mes-favoris.component.html',
  styleUrls: ['./mes-favoris.component.css']
})
export class MesFavorisComponent implements OnInit {
  private favoriService = inject(FavoriService);

  favoris: OffreStageResponse[] = [];
  loading: boolean = true;

  ngOnInit(): void {
    this.loadFavoris();
  }

  loadFavoris(): void {
    this.loading = true;
    this.favoriService.getMesFavoris().subscribe({
      next: (data) => {
        this.favoris = data;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }

  onFavoriChanged(offreId: number): void {
    this.favoris = this.favoris.filter(f => f.id !== offreId);
  }
}
