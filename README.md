# Compte Rendu - Projet Filmothèque

**Application Web de Gestion de Films avec Spring Boot 3**

---

## Informations du Projet

**Titre du Projet:** Filmothèque - Application CRUD de Gestion de Films  
**Technologies:** Spring Boot 3, Spring Security 6, PostgreSQL, Thymeleaf, Tailwind CSS  
**Architecture:** MVC (Model-View-Controller)  
**Date:** Novembre 2025  



## Projet

1. Page d'accueil
![](https://screendy-cdn.fra1.cdn.digitaloceanspaces.com/platfrom-v2/_files/file_1762046883557_Nov2Screenshot.png)
2. Page de connexion
![](https://screendy-cdn.fra1.cdn.digitaloceanspaces.com/platfrom-v2/_files/file_1762046949961_Nov2Screenshot2806x1446.png)
3. Liste des films (table)
![](https://screendy-cdn.fra1.cdn.digitaloceanspaces.com/platfrom-v2/_files/file_1762046998969_Nov2Screenshot2806x14461.png)
4. Formulaire d'ajout/modifier de film
![](https://screendy-cdn.fra1.cdn.digitaloceanspaces.com/platfrom-v2/_files/file_1762047057260_Nov2Screenshot1.png)
![](https://screendy-cdn.fra1.cdn.digitaloceanspaces.com/platfrom-v2/_files/file_1762047216212_Nov2Screenshot2806x14463.png)
5. Liste des catégories
![](https://screendy-cdn.fra1.cdn.digitaloceanspaces.com/platfrom-v2/_files/file_1762047161037_Nov2Screenshot2806x14462.png)
6. Formulaire d'ajout catégorie
![](https://screendy-cdn.fra1.cdn.digitaloceanspaces.com/platfrom-v2/_files/file_1762047476440_Nov2Screenshot3.png)
7. Page d'accueil connecté (user)
![](https://screendy-cdn.fra1.cdn.digitaloceanspaces.com/platfrom-v2/_files/file_1762047290961_Nov2Screenshot2.png)
8. Page d'accueil connecté (user)
![](https://screendy-cdn.fra1.cdn.digitaloceanspaces.com/platfrom-v2/_files/file_1762046998969_Nov2Screenshot2806x14461.png)


## Objectif du Projet

Développer une application web complète permettant la gestion d'une bibliothèque de films avec les fonctionnalités suivantes :
- Gestion CRUD (Create, Read, Update, Delete) des films
- Gestion des catégories de films
- Authentification et autorisation des utilisateurs
- Interface utilisateur moderne et responsive
- Persistance des données dans une base PostgreSQL

---

## Technologies Utilisées

### Backend
| Technologie | Version | Utilisation |
|------------|---------|-------------|
| **Java** | 17 | Langage de programmation |
| **Spring Boot** | 3.2.0 | Framework principal |
| **Spring Security** | 6.x | Authentification et autorisation |
| **Spring Data JPA** | 3.2.0 | Couche de persistance (ORM) |
| **Hibernate** | 6.x | Implémentation JPA |
| **PostgreSQL** | 15+ | Base de données relationnelle |
| **Lombok** | Latest | Réduction du code boilerplate |

### Frontend
| Technologie | Version | Utilisation |
|------------|---------|-------------|
| **Thymeleaf** | 3.2.0 | Moteur de templates |
| **Tailwind CSS** | 3.x (CDN) | Framework CSS moderne |
| **HTML5/CSS3** | - | Structure et style |

### Outils de Build
| Outil | Version | Utilisation |
|-------|---------|-------------|
| **Gradle** | 8.5 | Gestionnaire de build et dépendances |

---

## Architecture de l'Application

### Architecture MVC

```
┌─────────────────────────────────────────────────────────────┐
│                    COUCHE PRÉSENTATION                       │
│              (Templates Thymeleaf + Tailwind CSS)            │
│  index.html | login.html | affiche.html | form.html         │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                    COUCHE CONTRÔLEUR                         │
│                  (Spring MVC Controllers)                    │
│  HomeController | FilmController | CategorieController       │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                     COUCHE SÉCURITÉ                          │
│                   (Spring Security 6)                        │
│         SecurityConfig | BCryptPasswordEncoder               │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                      COUCHE SERVICE                          │
│                    (Business Logic)                          │
│    ServiceFilm | ServiceCategorie (+ Interfaces)             │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                    COUCHE REPOSITORY                         │
│                   (Spring Data JPA)                          │
│          FilmRepository | CategorieRepository                │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                      COUCHE ENTITÉ                           │
│                     (Domain Model)                           │
│                  Film | Categorie (JPA)                      │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                    BASE DE DONNÉES                           │
│                      (PostgreSQL)                            │
│                Tables: film | categorie                      │
└─────────────────────────────────────────────────────────────┘
```

---

## Modèle de Données

### Schéma de la Base de Données

#### Table: `categorie`
| Colonne | Type | Contraintes |
|---------|------|-------------|
| id | SERIAL | PRIMARY KEY |
| nom | VARCHAR(100) | NOT NULL |

#### Table: `film`
| Colonne | Type | Contraintes |
|---------|------|-------------|
| id | SERIAL | PRIMARY KEY |
| titre | VARCHAR(150) | NOT NULL |
| description | TEXT | - |
| anneeparution | INTEGER | - |
| categorie_id | INTEGER | FOREIGN KEY → categorie(id) |

### Relations
- **Categorie** → **Film** : One-to-Many
- Une catégorie peut contenir plusieurs films
- Chaque film appartient à une seule catégorie

### Diagramme ER

```
┌──────────────────┐          ┌──────────────────┐
│   CATEGORIE      │          │      FILM        │
├──────────────────┤          ├──────────────────┤
│ id (PK)          │ 1      * │ id (PK)          │
│ nom              │──────────│ titre            │
└──────────────────┘          │ description      │
                              │ anneeparution    │
                              │ categorie_id(FK) │
                              └──────────────────┘
```

---

## 🔐 Système de Sécurité

### Implémentation Spring Security 6

**Configuration:** `SecurityConfig.java`

#### 1. Encodage des Mots de Passe
- **BCryptPasswordEncoder** pour le hachage sécurisé
- Les mots de passe ne sont jamais stockés en clair

#### 2. Gestion des Utilisateurs
- **InMemoryUserDetailsManager** pour les utilisateurs
- Deux rôles définis: `USER` et `ADMIN`

#### 3. Utilisateurs Configurés

| Nom d'utilisateur | Mot de passe | Rôle | Permissions |
|-------------------|--------------|------|-------------|
| admin | admin | ADMIN | Accès complet CRUD |
| user1 | 1234 | USER | Lecture seule |

#### 4. Règles d'Autorisation

| Route | Accès | Méthodes HTTP |
|-------|-------|---------------|
| `/` | Public | GET |
| `/login` | Public | GET, POST |
| `/film/all` | Authentifié | GET |
| `/film/add` | ADMIN uniquement | GET, POST |
| `/film/update/{id}` | ADMIN uniquement | GET, POST |
| `/film/delete/{id}` | ADMIN uniquement | GET |
| `/categorie/**` | Authentifié | ALL |

#### 5. Sécurité au Niveau Méthode
```java
@PreAuthorize("hasRole('ADMIN')")
public String addFilm(@ModelAttribute Film film) {
    // Seul un ADMIN peut exécuter cette méthode
}
```

---

## Structure du Projet

```
filmotheque/
├── src/
│   ├── main/
│   │   ├── java/com/example/filmotheque/
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java          # Configuration Spring Security
│   │   │   ├── controller/
│   │   │   │   ├── HomeController.java          # Page d'accueil et login
│   │   │   │   ├── FilmController.java          # CRUD Films
│   │   │   │   └── CategorieController.java     # CRUD Catégories
│   │   │   ├── entity/
│   │   │   │   ├── Film.java                    # Entité JPA Film
│   │   │   │   └── Categorie.java               # Entité JPA Categorie
│   │   │   ├── repository/
│   │   │   │   ├── FilmRepository.java          # Repository JPA Film
│   │   │   │   └── CategorieRepository.java     # Repository JPA Categorie
│   │   │   ├── service/
│   │   │   │   ├── IServiceFilm.java            # Interface Service Film
│   │   │   │   ├── ServiceFilm.java             # Implémentation Service Film
│   │   │   │   ├── IServiceCategorie.java       # Interface Service Categorie
│   │   │   │   └── ServiceCategorie.java        # Implémentation Service Categorie
│   │   │   └── FilmothequeApplication.java      # Classe principale
│   │   └── resources/
│   │       ├── application.properties           # Configuration application
│   │       └── templates/
│   │           ├── index.html                   # Page d'accueil
│   │           ├── login.html                   # Page de connexion
│   │           ├── affiche.html                 # Liste des films (table)
│   │           ├── form.html                    # Formulaire film
│   │           ├── categories.html              # Liste des catégories
│   │           └── categorie-form.html          # Formulaire catégorie
│   └── test/
│       └── java/com/example/filmotheque/
│           └── FilmothequeApplicationTests.java # Tests unitaires
├── database/
│   ├── schema.sql                               # Script création tables
│   └── sample-data.sql                          # Données d'exemple
├── build.gradle                                 # Configuration Gradle
├── settings.gradle                              # Paramètres projet
└── README.md                                    # Documentation
```

---

## Fonctionnalités Implémentées

### 1. Gestion des Films (CRUD Complet)

#### CREATE - Ajouter un Film
- **Route:** `GET/POST /film/add`
- **Accès:** ADMIN uniquement
- **Fonctionnalité:** Formulaire pour créer un nouveau film
- **Validation:** Titre, année et catégorie obligatoires

#### READ - Afficher les Films
- **Route:** `GET /film/all`
- **Accès:** Tous les utilisateurs authentifiés
- **Fonctionnalité:** Liste tous les films dans un tableau
- **Affichage:** Titre, catégorie, année, description

#### UPDATE - Modifier un Film
- **Route:** `GET/POST /film/update/{id}`
- **Accès:** ADMIN uniquement
- **Fonctionnalité:** Formulaire pré-rempli pour modification
- **Validation:** Mêmes règles que CREATE

#### DELETE - Supprimer un Film
- **Route:** `GET /film/delete/{id}`
- **Accès:** ADMIN uniquement
- **Fonctionnalité:** Suppression avec confirmation JavaScript

### 2. Gestion des Catégories

#### Lister les Catégories
- **Route:** `GET /categorie/all`
- **Accès:** Tous les utilisateurs authentifiés
- **Affichage:** Table avec ID et nom

#### Ajouter une Catégorie
- **Route:** `GET/POST /categorie/add`
- **Accès:** ADMIN uniquement
- **Validation:** Nom obligatoire

#### Supprimer une Catégorie
- **Route:** `GET /categorie/delete/{id}`
- **Accès:** ADMIN uniquement
- **Cascade:** Supprime aussi les films associés

### 3. Authentification et Autorisation

#### Page de Connexion
- Formulaire personnalisé avec Tailwind CSS
- Messages d'erreur pour identifiants incorrects
- Message de succès après déconnexion
- Option "Se souvenir de moi"

#### Gestion de Session
- Création de session après connexion réussie
- Redirection automatique vers `/film/all`
- Déconnexion avec nettoyage de session

#### Contrôle d'Accès
- Vérification des rôles via `@PreAuthorize`
- Affichage conditionnel dans les templates (Thymeleaf Security)
- Redirection vers login si non authentifié

---

## Interface Utilisateur

### Design System - Shadcn UI Light Theme

**Palette de Couleurs:**
- **Background:** `white` / `zinc-50`
- **Text:** `zinc-900` (primaire) / `zinc-600` (secondaire)
- **Borders:** `zinc-200`
- **Buttons:** `zinc-900` (primaire) / `white` avec bordure (secondaire)
- **Hover:** `zinc-50` / `zinc-800`

**Composants:**
- Cards avec bordures subtiles
- Tables avec hover effects
- Formulaires avec états de focus
- Boutons avec transitions
- Navigation sticky

### Pages Développées

#### 1. Page d'Accueil (`index.html`)
- Hero section avec titre du projet
- Boutons de connexion/navigation
- Cards de fonctionnalités
- Design responsive

#### 2. Page de Connexion (`login.html`)
- Formulaire centré
- Affichage des comptes de test
- Messages d'erreur/succès
- Design épuré

#### 3. Liste des Films (`affiche.html`)
- **Format Table** avec colonnes:
  - Titre
  - Catégorie (badge)
  - Année
  - Description (tronquée)
  - Actions (Modifier, Supprimer)
- Navigation sticky
- Hover effects sur les lignes
- État vide avec message

#### 4. Formulaire Film (`form.html`)
- Champs: Titre, Description, Année, Catégorie
- Validation HTML5
- Mode création/édition dynamique
- Boutons Annuler/Enregistrer

#### 5. Liste des Catégories (`categories.html`)
- Table simple: ID, Nom, Actions
- Bouton Ajouter (ADMIN)
- Suppression avec confirmation

#### 6. Formulaire Catégorie (`categorie-form.html`)
- Champ unique: Nom
- Validation
- Design cohérent

---

## Configuration et Déploiement

### Configuration Base de Données

**Fichier:** `src/main/resources/application.properties`

```properties
# PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5432/filmotheque_db
spring.datasource.username=postgres
spring.datasource.password=Anzv10475
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# Server
server.port=8080

# Thymeleaf
spring.thymeleaf.cache=false
```

### Commandes de Déploiement

#### 1. Création de la Base de Données
```bash
psql -U postgres -c "CREATE DATABASE filmotheque_db;"
psql -U postgres -d filmotheque_db -f database/schema.sql
psql -U postgres -d filmotheque_db -f database/sample-data.sql
```

#### 2. Compilation du Projet
```bash
./gradlew build
```

#### 3. Lancement de l'Application
```bash
./gradlew bootRun
```

#### 4. Accès à l'Application
```
URL: http://localhost:8080
```

---

## Données d'Exemple

### Catégories Créées (8)
1. Action
2. Comédie
3. Drame
4. Science-Fiction
5. Horreur
6. Romance
7. Thriller
8. Animation

### Films Exemples (10)
1. **Inception** (2010) - Science-Fiction
2. **The Dark Knight** (2008) - Action
3. **Forrest Gump** (1994) - Drame
4. **Pulp Fiction** (1994) - Thriller
5. **Le Roi Lion** (1994) - Animation
6. **Intouchables** (2011) - Comédie
7. **The Matrix** (1999) - Science-Fiction
8. **Titanic** (1997) - Romance
9. **The Shining** (1980) - Horreur
10. **Gladiator** (2000) - Action

---

## Tests et Validation

### Tests Effectués

#### 1. Tests Fonctionnels
- ✅ Connexion avec admin/admin
- ✅ Connexion avec user1/1234
- ✅ Ajout d'un nouveau film (ADMIN)
- ✅ Modification d'un film existant (ADMIN)
- ✅ Suppression d'un film (ADMIN)
- ✅ Affichage de la liste des films (USER)
- ✅ Tentative d'accès non autorisé (USER vers actions ADMIN)
- ✅ Ajout d'une catégorie (ADMIN)
- ✅ Suppression d'une catégorie (ADMIN)
- ✅ Déconnexion

#### 2. Tests de Sécurité
- ✅ Redirection vers login si non authentifié
- ✅ Blocage des routes admin pour USER
- ✅ Encodage BCrypt des mots de passe
- ✅ Session correctement créée et détruite
- ✅ CSRF protection active

#### 3. Tests d'Interface
- ✅ Responsive design (mobile, tablet, desktop)
- ✅ Hover effects fonctionnels
- ✅ Formulaires avec validation
- ✅ Messages d'erreur affichés
- ✅ Navigation intuitive

#### 4. Tests de Persistance
- ✅ Données sauvegardées en base
- ✅ Relations maintenues (Film → Categorie)
- ✅ Cascade delete fonctionnel
- ✅ Données persistantes après redémarrage

---

## Compétences Acquises

### Techniques
1. **Architecture MVC** - Séparation des responsabilités
2. **Spring Boot 3** - Framework moderne Java
3. **Spring Security 6** - Authentification et autorisation
4. **Spring Data JPA** - ORM et persistance
5. **PostgreSQL** - Base de données relationnelle
6. **Thymeleaf** - Templating côté serveur
7. **Tailwind CSS** - Framework CSS utilitaire
8. **Gradle** - Gestion de build
9. **Git** - Versioning (implicite)

### Concepts
1. **CRUD Operations** - Create, Read, Update, Delete
2. **Relations JPA** - One-to-Many, Many-to-One
3. **BCrypt** - Hachage de mots de passe
4. **Role-Based Access Control (RBAC)** - Gestion des permissions
5. **Repository Pattern** - Abstraction de la couche données
6. **Service Layer Pattern** - Logique métier
7. **Dependency Injection** - Inversion de contrôle
8. **RESTful URLs** - Conventions de nommage

---

## Améliorations Possibles

### Court Terme
1. **Pagination** - Pour les listes de films
2. **Recherche** - Par titre, catégorie, année
3. **Tri** - Colonnes triables dans le tableau
4. **Validation** - Côté serveur plus robuste
5. **Messages Flash** - Confirmation des actions

### Moyen Terme
1. **Upload d'images** - Affiches de films
2. **Évaluation** - Système de notes
3. **Commentaires** - Reviews des films
4. **Favoris** - Liste personnelle
5. **Export** - CSV/PDF des données

### Long Terme
1. **API REST** - Endpoints JSON
2. **Authentification JWT** - Pour API
3. **Base de données utilisateurs** - Au lieu de InMemory
4. **Rôles dynamiques** - Configuration en BDD
5. **Microservices** - Architecture distribuée
6. **Docker** - Containerisation
7. **CI/CD** - Pipeline automatisé

---


## Références et Documentation

### Documentation Officielle
1. [Spring Boot Documentation](https://spring.io/projects/spring-boot)
2. [Spring Security Reference](https://docs.spring.io/spring-security/reference/)
3. [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
4. [Thymeleaf Documentation](https://www.thymeleaf.org/documentation.html)
5. [PostgreSQL Documentation](https://www.postgresql.org/docs/)
6. [Tailwind CSS](https://tailwindcss.com/docs)

### Ressources Utilisées
- Stack Overflow pour le debugging
- Baeldung pour les tutoriels Spring
- GitHub pour les exemples de code
- Shadcn UI pour l'inspiration design

---

## Conclusion

Ce projet de Filmothèque démontre la maîtrise des concepts fondamentaux du développement web moderne avec Spring Boot 3:

### Points Forts
✅ **Architecture solide** - MVC bien structuré  
✅ **Sécurité robuste** - Spring Security 6 avec BCrypt  
✅ **Persistance efficace** - JPA/Hibernate avec PostgreSQL  
✅ **Interface moderne** - Tailwind CSS avec design Shadcn  
✅ **Code propre** - Utilisation de Lombok, séparation des couches  
✅ **Fonctionnalités complètes** - CRUD complet sur deux entités  

### Objectifs Atteints
- ✅ Application web fonctionnelle et déployable
- ✅ Base de données relationnelle avec relations
- ✅ Authentification et autorisation opérationnelles
- ✅ Interface utilisateur intuitive et responsive
- ✅ Code maintenable et extensible

### Valeur Pédagogique
Ce projet constitue une base solide pour comprendre:
- L'écosystème Spring
- Les architectures web modernes
- La sécurité applicative
- La persistance des données
- Les bonnes pratiques de développement

Le code source complet est disponible et documenté, prêt pour une démonstration ou une évaluation technique.

---

**Date de réalisation:** Novembre 2025  

