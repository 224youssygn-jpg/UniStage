import { Injectable, inject } from '@angular/core';
import jsPDF from 'jspdf';
import { CandidatureResponse } from '../models/candidature.model';
import { AuthResponse } from '../models/auth.model';
import { NotificationService } from './notification.service';

@Injectable({
  providedIn: 'root'
})
export class PdfExportService {
  private notificationService = inject(NotificationService);

  /**
   * Génère et télécharge le Récépissé Officiel de Candidature en PDF
   */
  exportCandidaturePDF(candidature: CandidatureResponse): void {
    try {
      const doc = new jsPDF();
      const currentDate = new Date().toLocaleDateString('fr-FR', {
        day: '2-digit', month: '2-digit', year: 'numeric', hour: '2-digit', minute: '2-digit'
      });

      // En-tête UniStage
      doc.setFillColor(30, 58, 138); // #1E3A8A Bleu Profond
      doc.rect(0, 0, 210, 28, 'F');
      
      doc.setTextColor(255, 255, 255);
      doc.setFont('helvetica', 'bold');
      doc.setFontSize(18);
      doc.text('🎓 UniStage - Université de Labé', 14, 18);

      doc.setFontSize(10);
      doc.setFont('helvetica', 'normal');
      doc.text(`Document généré le : ${currentDate}`, 135, 18);

      // Titre du Document
      doc.setTextColor(15, 23, 42);
      doc.setFont('helvetica', 'bold');
      doc.setFontSize(16);
      doc.text(`RÉCÉPISSÉ DE CANDIDATURE #${candidature.id}`, 14, 42);

      doc.setDrawColor(226, 232, 240);
      doc.line(14, 46, 196, 46);

      // Section 1 : Informations sur l'Étudiant
      doc.setFontSize(12);
      doc.setFont('helvetica', 'bold');
      doc.setTextColor(30, 58, 138);
      doc.text('1. INFORMATIONS SUR L\'ÉTUDIANT', 14, 58);

      doc.setFontSize(10);
      doc.setFont('helvetica', 'normal');
      doc.setTextColor(51, 65, 85);

      const nomComplet = `${candidature.prenomEtudiant || ''} ${candidature.nomEtudiant || ''}`.trim() || 'Non spécifié';
      doc.text(`• Nom & Prénom : ${nomComplet}`, 18, 67);
      doc.text(`• Email : ${candidature.emailEtudiant || 'Non renseigné'}`, 18, 74);
      doc.text(`• Matricule : ${candidature.matriculeEtudiant || 'Non renseigné'}`, 18, 81);
      if (candidature.ineEtudiant) {
        doc.text(`• INE : ${candidature.ineEtudiant}`, 18, 88);
      }
      doc.text(`• Filière & Niveau : ${candidature.filiereEtudiant || 'Informatique'} (${candidature.niveauEtudiant || 'L3'})`, 18, 95);

      // Section 2 : Informations sur l'Offre & Entreprise
      doc.setFontSize(12);
      doc.setFont('helvetica', 'bold');
      doc.setTextColor(30, 58, 138);
      doc.text('2. OFFRE DE STAGE ET ENTREPRISE', 14, 110);

      doc.setFontSize(10);
      doc.setFont('helvetica', 'normal');
      doc.setTextColor(51, 65, 85);

      doc.text(`• Entreprise partenaire : ${candidature.raisonSocialeEntreprise || 'Non spécifiée'}`, 18, 119);
      doc.text(`• Intitulé de l'offre : ${candidature.titreOffre || 'Stage'}`, 18, 126);
      doc.text(`• Lieu du stage : ${candidature.lieuOffre || 'Labé'}`, 18, 133);
      doc.text(`• Date de soumission : ${candidature.dateSoumission ? new Date(candidature.dateSoumission).toLocaleDateString('fr-FR') : currentDate}`, 18, 140);

      // Section 3 : Statut Actuel
      doc.setFontSize(12);
      doc.setFont('helvetica', 'bold');
      doc.setTextColor(30, 58, 138);
      doc.text('3. STATUT DE LA CANDIDATURE', 14, 155);

      let statutLabel = 'EN ATTENTE D\'EXAMEN';
      let statutColor = [217, 119, 6]; // Ambre
      if (candidature.statut === 'ACCEPTEE') {
        statutLabel = 'CANDIDATURE ACCEPTÉE 🎉';
        statutColor = [13, 148, 136]; // Teal
      } else if (candidature.statut === 'REJETEE') {
        statutLabel = 'CANDIDATURE NON RETENUE ❌';
        statutColor = [220, 38, 38]; // Rouge
      }

      doc.setFillColor(statutColor[0], statutColor[1], statutColor[2]);
      doc.rect(18, 162, 100, 10, 'F');

      doc.setTextColor(255, 255, 255);
      doc.setFont('helvetica', 'bold');
      doc.setFontSize(10);
      doc.text(statutLabel, 22, 168.5);

      // Lettre de motivation si présente
      if (candidature.lettreMotivation) {
        doc.setTextColor(15, 23, 42);
        doc.setFont('helvetica', 'bold');
        doc.setFontSize(11);
        doc.text('Motivation transmise :', 14, 185);

        doc.setFont('helvetica', 'normal');
        doc.setFontSize(9);
        doc.setTextColor(71, 85, 105);
        const splitText = doc.splitTextToSize(candidature.lettreMotivation, 175);
        doc.text(splitText, 18, 193);
      }

      // Pied de page officiel
      doc.setDrawColor(226, 232, 240);
      doc.line(14, 275, 196, 275);
      doc.setFontSize(8);
      doc.setFont('helvetica', 'normal');
      doc.setTextColor(148, 163, 184);
      doc.text('Plateforme UniStage - Université de Labé • Document officiel de suivi de stage', 50, 282);

      // Sauvegarde et téléchargement
      doc.save(`Recepisse_Candidature_${candidature.id}.pdf`);
      this.notificationService.showSuccess(`Récépissé PDF #${candidature.id} téléchargé avec succès !`);
    } catch (error) {
      console.error('Erreur génération PDF:', error);
      this.notificationService.showError('Échec de la génération du fichier PDF. Veuillez réessayer.');
    }
  }

  /**
   * Génère et télécharge la Fiche Profil Synthèse de l'Étudiant en PDF
   */
  exportProfilEtudiantPDF(user: AuthResponse | null, candidatures: CandidatureResponse[]): void {
    try {
      const doc = new jsPDF();
      const currentDate = new Date().toLocaleDateString('fr-FR');

      // En-tête
      doc.setFillColor(30, 58, 138);
      doc.rect(0, 0, 210, 28, 'F');
      
      doc.setTextColor(255, 255, 255);
      doc.setFont('helvetica', 'bold');
      doc.setFontSize(18);
      doc.text('🎓 UniStage - Fiche Profil Étudiant', 14, 18);

      // Infos Profil
      doc.setTextColor(15, 23, 42);
      doc.setFontSize(14);
      doc.setFont('helvetica', 'bold');
      doc.text(`Étudiant : ${user?.prenom || ''} ${user?.nom || ''}`, 14, 42);

      doc.setFontSize(10);
      doc.setFont('helvetica', 'normal');
      doc.setTextColor(71, 85, 105);
      doc.text(`• Adresse Email : ${user?.email || 'N/A'}`, 18, 51);
      doc.text(`• Rôle Système : ${user?.role || 'ETUDIANT'}`, 18, 58);
      doc.text(`• Date d'édition du dossier : ${currentDate}`, 18, 65);

      doc.setDrawColor(226, 232, 240);
      doc.line(14, 72, 196, 72);

      // Tableau des candidatures
      doc.setFontSize(12);
      doc.setFont('helvetica', 'bold');
      doc.setTextColor(30, 58, 138);
      doc.text(`HISTORIQUE DES CANDIDATURES SOU MISES (${candidatures.length})`, 14, 83);

      let yPos = 95;
      if (candidatures.length === 0) {
        doc.setFontSize(10);
        doc.setFont('helvetica', 'normal');
        doc.setTextColor(100, 116, 139);
        doc.text('Aucune candidature enregistrée pour le moment.', 18, yPos);
      } else {
        // En-tête tableau
        doc.setFillColor(241, 245, 249);
        doc.rect(14, 88, 182, 8, 'F');
        doc.setFontSize(9);
        doc.setFont('helvetica', 'bold');
        doc.setTextColor(15, 23, 42);
        doc.text('Offre', 18, 93.5);
        doc.text('Entreprise', 80, 93.5);
        doc.text('Statut', 145, 93.5);

        yPos = 103;
        candidatures.forEach((cand, index) => {
          if (yPos > 260) {
            doc.addPage();
            yPos = 20;
          }

          doc.setFont('helvetica', 'normal');
          doc.setFontSize(9);
          doc.setTextColor(51, 65, 85);
          
          const titre = cand.titreOffre || 'Stage';
          const entreprise = cand.raisonSocialeEntreprise || 'Entreprise';
          const statut = cand.statut || 'EN_ATTENTE';

          doc.text(titre.substring(0, 32), 18, yPos);
          doc.text(entreprise.substring(0, 28), 80, yPos);
          doc.text(statut, 145, yPos);

          doc.setDrawColor(241, 245, 249);
          doc.line(14, yPos + 3, 196, yPos + 3);

          yPos += 10;
        });
      }

      // Pied de page
      doc.setFontSize(8);
      doc.setTextColor(148, 163, 184);
      doc.text('UniStage - Université de Labé', 80, 282);

      doc.save(`Fiche_Profil_Etudiant.pdf`);
      this.notificationService.showSuccess('Fiche Profil PDF téléchargée avec succès !');
    } catch (error) {
      console.error('Erreur génération PDF profil:', error);
      this.notificationService.showError('Échec de la génération du PDF Profil. Veuillez réessayer.');
    }
  }
}
