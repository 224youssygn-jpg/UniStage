import { Routes } from '@angular/router';
import { HomeComponent } from './features/public/home/home.component';
import { LoginComponent } from './features/auth/login/login.component';
import { RegisterComponent } from './features/auth/register/register.component';
import { CreerOffreComponent } from './features/entreprise/creer-offre/creer-offre.component';
import { MesCandidaturesComponent } from './features/etudiant/mes-candidatures/mes-candidatures.component';
import { MesFavorisComponent } from './features/etudiant/mes-favoris/mes-favoris.component';
import { MesOffresComponent } from './features/entreprise/mes-offres/mes-offres.component';
import { CandidaturesOffreComponent } from './features/entreprise/candidatures-offre/candidatures-offre.component';
import { AdminDashboardComponent } from './features/admin/dashboard/admin-dashboard.component';
import { GestionEntreprisesComponent } from './features/admin/gestion-entreprises/gestion-entreprises.component';
import { SupervisionOffresComponent } from './features/admin/supervision-offres/supervision-offres.component';
import { authGuard } from './core/guards/auth.guard';
import { roleGuard } from './core/guards/role.guard';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'auth/login', component: LoginComponent },
  { path: 'auth/register', component: RegisterComponent },
  
  // Routes protégées Étudiant
  { 
    path: 'etudiant/mes-candidatures', 
    component: MesCandidaturesComponent,
    canActivate: [authGuard, roleGuard(['ETUDIANT'])]
  },
  { 
    path: 'etudiant/mes-favoris', 
    component: MesFavorisComponent,
    canActivate: [authGuard, roleGuard(['ETUDIANT'])]
  },

  // Routes protégées Entreprise
  { 
    path: 'entreprise/mes-offres', 
    component: MesOffresComponent,
    canActivate: [authGuard, roleGuard(['ENTREPRISE', 'ADMIN'])]
  },
  { 
    path: 'entreprise/creer-offre', 
    component: CreerOffreComponent,
    canActivate: [authGuard, roleGuard(['ENTREPRISE', 'ADMIN'])]
  },
  { 
    path: 'entreprise/offres/:id/candidatures', 
    component: CandidaturesOffreComponent,
    canActivate: [authGuard, roleGuard(['ENTREPRISE', 'ADMIN'])]
  },

  // Routes protégées Administrateur
  { 
    path: 'admin/dashboard', 
    component: AdminDashboardComponent,
    canActivate: [authGuard, roleGuard(['ADMIN'])]
  },
  { 
    path: 'admin/entreprises', 
    component: GestionEntreprisesComponent,
    canActivate: [authGuard, roleGuard(['ADMIN'])]
  },
  { 
    path: 'admin/offres', 
    component: SupervisionOffresComponent,
    canActivate: [authGuard, roleGuard(['ADMIN'])]
  },

  { path: '**', redirectTo: '' }
];
