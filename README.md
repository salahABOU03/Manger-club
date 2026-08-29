# 🏄 Surf Club Manager — JavaFX / FXML Desktop Client Application

> Application de bureau interactive développée en **Java 11**, **JavaFX 13** et **FXML** pour l'administration et la gestion opérationnelle d'un club de surf (tableau de bord, affectation des moniteurs et suivi des cours). Consomme l'API REST Spring Boot via **HttpClient** et **Jackson**.

![Java](https://img.shields.io/badge/Java-11-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/GUI-JavaFX_13_/_FXML-FF5722?style=for-the-badge)
![Architecture](https://img.shields.io/badge/Architecture-Desktop_MVC-59666C?style=for-the-badge)
![Jackson](https://img.shields.io/badge/JSON_Parser-Jackson_2.17-2D7DD2?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

---

## 📌 Présentation du Projet

**Surf Club Manager** est l'interface client de bureau (GUI) permettant aux gestionnaires et administrateurs d'un club de surf de superviser les activités quotidiennes :

- 📊 **Tableau de Bord Interactif** : Visualisation en temps réel de tous les cours programmés et de la liste des moniteurs disponibles via des composants `TableView`.
- 🏄‍♂️ **Gestion des Moniteurs** : Enregistrement de nouveaux moniteurs certifiés et gestion de leurs profils.
- 📅 **Affectation des Cours** : Attribution dynamique des moniteurs aux sessions de surf selon leurs disponibilités et statuts.
- 🔄 **Communication API REST** : Consommation asynchrone des services backend Spring Boot via le client natif `java.net.http.HttpClient` et désérialisation JSON via `Jackson ObjectMapper`.

---

## 🏗️ Architecture & Structure du Code

Le projet respecte le patron architectural **MVC (Modèle-Vue-Contrôleur)** appliqué à JavaFX :

```
Manger-club/
├── pom.xml                                   # Configuration Maven & dépendances JavaFX 13 / Jackson
├── nbactions.xml                             # Actions de configuration NetBeans / IDE
├── src/main/java/com/aipulse/manager/
│   ├── App.java                              # Point d'entrée de l'application JavaFX (Stage & Scene)
│   ├── controller/                           # Contrôleurs d'interface utilisateur (FXML)
│   │   ├── MainController.java               # Contrôleur principal de navigation
│   │   ├── DashboardController.java          # Gestion du tableau de bord (Tables de cours et moniteurs)
│   │   ├── AjouterMoniteurController.java    # Formulaire d'ajout de moniteur
│   │   └── AffecterMoniteurController.java   # Module d'affectation des moniteurs aux cours
│   ├── model/                                # Modèles de données (POJOs JavaFX)
│   │   ├── Course.java                       # Modèle Cours (Date, Activité, Statut, Moniteur)
│   │   └── User.java                         # Modèle Utilisateur / Moniteur (Rôles & Identifiants)
│   └── service/                              # Couche de communication avec l'API Backend REST
│       ├── CourseService.java                # Client HTTP pour /api/courses (GET, POST)
│       └── UserService.java                  # Client HTTP pour /api/users
│
└── src/main/resources/
    ├── fxml/                                 # Vues graphiques déclaratives FXML
    │   ├── main.fxml                         # Écran d'accueil et structure générale
    │   ├── dashboard.fxml                    # Vue tableau de bord avec TableViews
    │   ├── AjouterMoniteur.fxml              # Vue formulaire d'ajout
    │   └── AffecterMoniteur.fxml             # Vue d'affectation
    └── images/
        └── logo.png                          # Logo & assets graphiques de l'application
```

---

## 🔌 Intégration Client-Serveur (API REST)

L'application consomme directement les endpoints du backend Spring Boot :

```
[ Application Desktop JavaFX ]
         │
         │  HTTP GET / POST (java.net.http.HttpClient)
         │  JSON Serialization / Deserialization (Jackson 2.17)
         ▼
[ Backend REST API - Spring Boot (localhost:8080) ]
         │
         ▼
[ Base de Données MySQL / PostgreSQL ]
```

- `CourseService` : Récupération des cours (`/api/courses`) avec support `JavaTimeModule` pour les champs `LocalDateTime`.
- `UserService` : Gestion des moniteurs et des rôles (`/api/users`).

---

## 🚀 Fonctionnalités Clés

| Module | Fonctionnalité |
|---|---|
| 📈 **Dashboard** | Affichage tabulaire synchronisé des cours (Date, Activité, Statut, Moniteur) et des moniteurs disponibles. |
| ➕ **Ajout de Moniteur** | Interface dédiée pour ajouter un nouveau moniteur avec validation des champs. |
| 🎯 **Affectation** | Sélection d'un cours et association d'un moniteur certifié avec mise à jour immédiate côté serveur. |
| 🎨 **Design Moderne** | Interface soignée avec FXML, composants JavaFX réactifs et propriétés observables (`ObservableList`, `SimpleStringProperty`). |

---

## ⚙️ Installation & Lancement

### Prérequis
- **Java JDK 11** ou supérieur
- **Maven 3.8+**
- Le backend Spring Boot démarré sur `http://localhost:8080`

### 1. Cloner le projet
```bash
git clone https://github.com/salahABOU03/Manger-club.git
cd Manger-club
```

### 2. Compiler et exécuter avec le plugin JavaFX Maven
```bash
mvn clean compile javafx:run
```

---

## 👤 Auteur
**Salah Eddine Abouelkemhe** — Développeur Full-Stack & Spécialiste Java
