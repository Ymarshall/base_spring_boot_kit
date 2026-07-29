# Diagramme de contexte (C4 — niveau 1)

Vue externe du système : qui l'utilise et avec quels systèmes il interagit.

```mermaid
C4Context
    title Diagramme de contexte — reference-app

    Person(user, "Utilisateur / Client API", "Consomme l'API REST (humain, front, ou autre service)")
    Person(ops, "Ops / SRE", "Supervise santé et métriques")

    System(app, "reference-app", "API Spring Boot — logique métier, persistance, sécurité")

    System_Ext(postgres, "PostgreSQL", "Base de données relationnelle")
    System_Ext(observability, "Plateforme d'observabilité", "Agrège health / métriques Actuator (optionnel)")

    Rel(user, app, "HTTPS / JSON", "REST + OpenAPI")
    Rel(ops, app, "HTTPS", "Actuator (/actuator)")
    Rel(app, postgres, "JDBC", "Lecture / écriture")
    Rel(app, observability, "Scraping / push", "Health, info, métriques")
```

## Périmètre

| Élément | Rôle |
|---------|------|
| **reference-app** | Système livré par ce template |
| **Utilisateur / Client API** | Consommateur authentifié de l'API |
| **PostgreSQL** | Persistance (migrations Flyway) |
| **Observabilité** | Consommation des endpoints Actuator (à brancher selon le projet) |

## Hors périmètre (à ce stade)

- Front-end, IdP externe (OAuth2/OIDC) — à documenter via ADR si ajoutés
- Message broker, cache distribué — hors socle initial

Voir aussi : [`container-diagram.md`](./container-diagram.md).
