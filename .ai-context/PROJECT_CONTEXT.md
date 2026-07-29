# Contexte projet (résumé condensé pour agent IA)

> Ce fichier est le PREMIER fichier à lire par un agent IA en début de session, avant d'explorer le code.
> Objectif : donner le contexte essentiel sans avoir à relire tout le repo (réduction du coût en tokens).
> Il doit rester COURT (< 150 lignes). Mettre les détails dans `docs/`, pas ici.

## Quoi
<Une phrase décrivant ce que fait le projet>

## Stack
- Java 21, Spring Boot 3.3, Maven Wrapper (`./mvnw`)
- Web, Validation, Security, OpenAPI, JPA, Flyway, MapStruct, Lombok, Actuator
- PostgreSQL (Docker Compose) ; tests : JUnit 5, Testcontainers

## Structure (voir docs/architecture/package-structure.md)
Packages : `config`, `common`, `security`, `audit`, `exception`, `feature.<slug>.{controller,service,…}`.
DTO en frontière d'API, jamais d'entité JPA exposée directement.
Migrations Flyway ; Hibernate en `ddl-auto: validate`.

## Conventions clés (voir docs/architecture/conventions.md et CONTRIBUTING.md)
- Commits atomiques, format `type(scope): description`
- Injection par constructeur uniquement
- Un ADR pour toute décision d'architecture structurante (dossier `docs/adr/`)
- Une spec avant toute feature significative (dossier `docs/specs/`)

## Où regarder selon la tâche
| Tâche | Fichiers à consulter |
|---|---|
| Comprendre une décision d'archi passée | `docs/adr/` (index dans `docs/adr/README.md`) |
| Diagrammes C4 / séquences | `docs/architecture/*-diagram*.md` |
| Comprendre le besoin métier d'une feature | `docs/specs/` |
| Doc d'une feature (objectif, BR, API, …) | `docs/features/<slug>.md` (ex. `user-management.md`) |
| Ajouter une feature | Suivre le pattern décrit dans `docs/architecture/conventions.md` |
| Setup local | `docs/onboarding/setup.md` (+ `docker compose up -d`) |
| Schéma / migrations | `docs/database/README.md` |
| Modifier la config | `src/main/resources/application*.yml` |

## Décisions actives à connaître
- Voir `docs/adr/README.md` pour la liste à jour. Ne pas remettre en cause une décision `Accepté` sans créer un nouvel ADR.

## Ne pas faire
- Ne pas mettre de logique métier dans les controllers
- Ne pas exposer les entités JPA directement dans les réponses API
- Ne pas laisser Hibernate créer/modifier le schéma (`ddl-auto` hors `validate`)
- Ne pas committer sans que `./mvnw verify` passe
