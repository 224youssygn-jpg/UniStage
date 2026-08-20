# 🎓 UniStage - Plateforme de Gestion des Offres de Stage de l'Université de Labé

UniStage est une application web complète et réactive permettant de gérer l'intégralité du cycle de vie des offres de stage à l'Université de Labé. Elle connecte de manière sécurisée les **Étudiants**, les **Entreprises**, et la **Direction de l'Université (Administrateurs)**.

---

## Compte Administrateur par Défaut

Au démarrage du backend Spring Boot, un compte Administrateur initial est automatiquement créé s'il est absent :
- **Page de connexion** : `http://localhost:4200/auth/login`
- **Email** : `admin@unistage.edu.gn`
- **Mot de passe** : `admin123`
- **Rôle** : `ADMIN`

---

## Architecture Générale

- **Backend** : Java 17+, Spring Boot 3.2.3, Spring Data JPA, Spring Security (JWT), Maven.
- **Frontend** : Angular 17+ (Architecture Standalone Components, Control Flow `@if`/`@for`/`@switch`, Reactive Forms, Signals, HttpClient Interceptors, jsPDF).
- **Base de Données** : MySQL 8.x (`unistage_db` sur `localhost:3306`).
- **Ports applicatifs** :
  - Backend Spring Boot : `http://localhost:8081`
  - Frontend Angular : `http://localhost:4200`

---

## Prérequis

Avant d'installer et de démarrer le projet, vérifiez que les outils suivants sont installés sur votre système avec les versions requises :

| Logiciel / Outil | Version requise | Commande de vérification |
| :--- | :--- | :--- |
| **Java JDK** | 17 ou supérieur | `java -version` |
| **Apache Maven** | 3.8 ou supérieur | `mvn -version` |
| **Node.js** | 18 ou supérieur | `node -v` |
| **npm** | 9 ou supérieur | `npm -v` |
| **MySQL Server** | 8.0 ou supérieur | `mysql --version` |

---

## Guide d'Installation et de Lancement

### 1. Base de Données (MySQL)
Lancez votre serveur MySQL (ex: WampServer, XAMPP ou service MySQL local) et créez la base de données :
```sql
CREATE DATABASE IF NOT EXISTS unistage_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

**Configuration MySQL backend (`application.properties`)** :
Par défaut, le fichier `backend/src/main/resources/application.properties` contient les accès suivants :
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/unistage_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
```
*Si votre environnement MySQL utilise un identifiant ou mot de passe différent (ex: `root` / `root`), modifiez ces clés dans `application.properties` avant le démarrage.*

### 2. Démarrage du Backend (Spring Boot)
Dans un terminal, naviguez dans le dossier `backend` et lancez le serveur :
```bash
cd backend
mvn spring-boot:run
```
Le backend est prêt sur `http://localhost:8081`.

### 3. Démarrage du Frontend (Angular)
Dans un second terminal, naviguez dans le dossier `frontend` et lancez l'application :
```bash
cd frontend
npm install
npx ng serve --port 4200
```
L'application web est accessible dans votre navigateur sur `http://localhost:4200`.

---

## Structure du Projet

L'application est structurée de manière modulaire entre le backend Spring Boot et le frontend Angular :

```text
UniStage/
├── backend/
│   └── src/main/java/com/unistage/
│       ├── config/        # Configurations globales (Sécurité Spring Security, CORS, Beans)
│       ├── controller/    # Contrôleurs REST exposant les endpoints de l'API
│       ├── dto/           # Objets de transfert de données (Request & Response DTOs)
│       ├── entity/        # Entités JPA cartographiées sur les tables MySQL
│       ├── exception/     # Gestionnaire centralisé d'exceptions et réponses d'erreurs HTTP
│       ├── repository/    # Interfaces Spring Data JPA d'accès à la base de données
│       ├── security/      # Composants de sécurité JWT (filtres, token provider, entrypoint)
│       └── service/       # Logique métier applicative (AuthService, CandidatureService, etc.)
│
├── frontend/
│   └── src/app/
│       ├── core/          # Services singletons, modèles TypeScript, gardes et interceptors HTTP
│       ├── features/      # Modules fonctionnels par domaine (auth, etudiant, entreprise, admin)
│       └── shared/        # Composants UI réutilisables (Navbar, OfferCard, Timeline, Pagination)
│
├── postman/              # Collection Postman d'intégration et de test des endpoints API
└── README.md             # Documentation générale du projet
```

---

## Rôles et Permissions

L'application applique un contrôle d'accès strict basé sur les rôles (RBAC) :

1. **Visiteur (Non authentifié)** :
   - Consultation des offres de stage ouvertes.
   - Utilisation de la barre de recherche et des filtres multicritères (mots-clés, ville, secteur).
   - Accès aux formulaires de connexion et d'inscription (Étudiant ou Entreprise).

2. **Étudiant** :
   - Téléversement et gestion du CV officiel au format PDF (max 5 Mo).
   - Dépôt de candidatures avec lettre de motivation obligatoire.
   - Visualisation du score de correspondance de compétences (🔥 % Match).
   - Gestion d'une liste d'offres favorites (❤️).
   - Suivi visuel des candidatures via la timeline d'avancement et export du récépissé PDF.
   - Réception de notifications in-app lors du changement de statut d'une candidature.

3. **Entreprise** :
   - Inscription de l'entreprise (en attente de validation administrative).
   - *Après validation par un administrateur* : création, modification, clôture et suppression d'offres de stage.
   - Consultation des candidatures reçues par offre avec accès direct au CV PDF et à la lettre de motivation des candidats.
   - Validation ou refus des candidatures.
   - Réception de notifications in-app lors du dépôt d'une nouvelle candidature.

4. **Administrateur (Direction de l'Université)** :
   - Validation et modération des nouveaux comptes entreprises.
   - Supervision globale des offres de stage et modération des contenus.
   - Accès au tableau de bord analytique et statistiques (offres, candidatures, taux d'acceptation).
   - Réception de notifications in-app lors de l'inscription d'une nouvelle entreprise.

---

## Tester l'API avec Postman

Une collection Postman préconfigurée est disponible sous `UniStage_Postman_Collection.json` (ou dans le dossier `postman/`).

### Procédure d'utilisation :
1. **Importer la collection** : Dans Postman, cliquez sur **Import** et chargez le fichier `UniStage_Postman_Collection.json`.
2. **Authentification** : Exécutez la requête `POST /api/auth/login` (ex: avec `admin@unistage.edu.gn` / `admin123`). Récupérez le jeton JWT (`token`) retourné dans la réponse JSON.
3. **Exécution des requêtes protégées** : Sur chaque requête nécessitant une autorisation, ouvrez l'onglet **Authorization**, sélectionnez le type **Bearer Token** et insérez le jeton JWT.

---

## Description des Fonctionnalités Métier

### Notifications In-App
- Notifications en temps réel via une cloche 🔔 interactive en entête avec badge réactif d'éléments non lus.
- Déclenchement automatique pour le suivi de candidature, la validation d'entreprise et les réceptions d'offres.
- Marquage individuel ou groupé (*Tout marquer comme lu*) réinitialisant le compteur.

### Gestion des CV et Validation
- Téléversement et stockage physique des fichiers CV au format PDF (`uploads/cv/`) avec validation MIME et taille (< 5 Mo).
- Règle métier stricte : le candidat doit posséder un CV enregistré sur son profil et rédiger une lettre de motivation non vide pour pouvoir postuler.
- Téléchargement et consultation directe du CV par l'entreprise réceptrice.

### Matching de Compétences
- Algorithme de calcul du ratio direct de correspondance entre le profil étudiant et les compétences requises par l'offre.
- Affichage dynamique du badge **`🔥 XX% Match`** sur les cartes d'offres.

### Localisation des Entreprises
- Champ de localisation (adresse et ville) associable à chaque entreprise et offre de stage.
- Badge avec icône **`📍`** sur les cartes d'offres et filtre de recherche par ville.

### Recherche et Filtres
- Recherche multicritère combinant mots-clés, localisation et secteur d'activité.
- Affichage dynamique de puces de filtres actifs (*Filter Chips*) permettant de réinitialiser un critère en un clic.

### Favoris Étudiants
- Gestion d'une liste d'offres favorites (❤️) pour les étudiants, accessibles depuis leur espace.

### Export PDF Récépissés et Fiche Profil
- Génération côté client (jsPDF) de récépissés officiels de candidature imprimables.
- Export de la fiche profil étudiant résumant son parcours et ses candidatures.

### Mode Sombre / Clair et Layout Responsive
- Basculement instantané de thème (Sombre/Clair) via les Signals Angular (`ThemeService`) avec persistance local Storage.
- Navigation réactive adaptée aux mobiles et tablettes avec menu hamburger.
