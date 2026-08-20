import { Component, Input } from '@angular/core';
import { StatutCandidature } from '../../../core/models/candidature.model';

@Component({
  selector: 'app-candidature-timeline',
  standalone: true,
  imports: [],
  templateUrl: './candidature-timeline.component.html',
  styleUrls: ['./candidature-timeline.component.css']
})
export class CandidatureTimelineComponent {
  @Input({ required: true }) statut: StatutCandidature = 'EN_ATTENTE';

  get step1Done(): boolean { return true; }
  get step2Done(): boolean { return this.statut === 'ACCEPTEE' || this.statut === 'REJETEE'; }
  get step2Active(): boolean { return this.statut === 'EN_ATTENTE'; }
  get step3Done(): boolean { return this.statut === 'ACCEPTEE' || this.statut === 'REJETEE'; }
}
