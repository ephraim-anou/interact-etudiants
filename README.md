# InterAct

Application web de gestion des interventions techniques pour l'entreprise (fictive) **TechLine** : clients, techniciens et interventions.
Projet réalisé en **BTS SIO, option SLAM** – Lycée Auguste Blanqui, 2025-2026.

## Fonctionnalités

- **Clients** : liste, fiche détaillée, création, modification et suppression
- **Techniciens** : liste, ajout et suppression
- **Interventions** : planification, suivi et fiche détaillée, avec un statut (`PLANIFIEE`, `EN_COURS`, `TERMINEE`, `ANNULEE`)
- **Page de connexion** et page d'accueil

## Architecture

Application Spring Boot en couches, avec des pages générées côté serveur :

| Couche | Dossier | Rôle |
|---|---|---|
| Présentation | `controller/`, `templates/` | Contrôleurs Spring MVC et pages Thymeleaf (fragments d'en-tête et de pied de page communs) |
| Métier | `service/` | Règles de gestion des clients, techniciens et interventions |
| Données | `repository/`, `domain/` | Spring Data JPA, entités `Client`, `Technicien`, `Intervention` |

Les données sont stockées dans une base **H2** enregistrée sur disque (`data/`), créée automatiquement à partir des entités.

## Technologies

Java · Kotlin (énumération des statuts) · Spring Boot · Spring MVC · Spring Data JPA · Bean Validation · Thymeleaf · H2 · Gradle

## Lancer le projet

Prérequis : Java 17 ou plus récent.

```bash
./gradlew bootRun
```

Puis ouvrir http://localhost:8080. La console de la base est disponible sur http://localhost:8080/h2-console.

## Auteur

Ephraïm Anou – [Portfolio](https://ephraim-anou.github.io) · [GitHub](https://github.com/ephraim-anou)
