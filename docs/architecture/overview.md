# Architecture

## Vue d'ensemble

Organisation **par feature** (modules verticaux), avec couches internes classiques :

```
feature.<slug>.controller  ->  service  ->  repository  ->  DB
              (DTO/mapper)       (métier)      (JPA)
```

Packages transverses du socle : `config`, `common`, `security`, `audit`, `exception`.

- **Controller** : validation d'entrée, mapping DTO, aucune logique métier
- **Service** : logique métier, transactions (`@Transactional`), orchestration
- **Repository** : accès aux données via Spring Data JPA
- **Domain** : entités JPA, invariants métier portés par le domaine quand pertinent
- **Mapper** : conversion Domain ↔ DTO via MapStruct
- **config / security** : OpenAPI, SecurityFilterChain, beans transverses
- **Migrations** : Flyway (`src/main/resources/db/migration/`) — Hibernate en `ddl-auto: validate`

Détail : [`package-structure.md`](./package-structure.md).

## Gestion des erreurs

Un `GlobalExceptionHandler` (`@RestControllerAdvice`) dans `exception/` centralise la transformation des exceptions métier en réponses HTTP cohérentes.

## Configuration par profil

- `application.yml` : configuration commune
- `application-dev.yml` : environnement local
- `application-test.yml` : exécution des tests (Testcontainers)
- `application-prod.yml` : production (valeurs injectées via variables d'environnement, jamais en dur)

## Évolution de l'architecture

Toute décision structurante (choix de base de données, message broker, stratégie d'authentification, etc.) doit être documentée via un ADR dans [`../adr`](../adr), pas uniquement ici. Ce fichier décrit l'état actuel ; les ADR expliquent le pourquoi et l'historique.
