# Spring Boot Reference Project

Projet de référence Spring Boot destiné à servir de **point de départ** pour tout nouveau projet backend.
Il incarne les best practices de l'équipe en matière d'architecture, de tests, de documentation et de conventions de développement.

## Pourquoi ce repo existe

- Démarrer un nouveau projet en clonant une base saine plutôt qu'en repartant de zéro
- Garantir une cohérence entre projets (structure, conventions, outillage)
- Faciliter la prise en main par un nouveau développeur ou par un agent IA

## Stack

- Java 21, Spring Boot 3.3, Maven Wrapper (`./mvnw`)
- Socle : Spring Web, Validation, Security, OpenAPI (springdoc), JPA, Flyway, MapStruct, Lombok, Actuator
- PostgreSQL (Docker Compose local) + Testcontainers

## Démarrage rapide

```bash
git clone <url> mon-nouveau-projet
cd mon-nouveau-projet
rm -rf .git && git init
docker compose up -d
./mvnw spring-boot:run
```

Détails : [`docs/onboarding/setup.md`](./docs/onboarding/setup.md).

## Structure du projet

```
com.example.referenceapp/
├── config/       # Config Spring transverse (OpenAPI, …)
├── common/       # Utilitaires partagés entre features
├── security/     # Authentification / autorisation
├── audit/        # Traçabilité des actions
├── exception/    # Exceptions métier + handler global
└── feature/      # Modules métier (ex. feature/exampleitem/…)
    └── <slug>/
        ├── controller/
        ├── service/
        ├── repository/
        ├── domain/
        ├── dto/
        └── mapper/
```

## Documentation

```
docs/
├── architecture/   # Vue d'ensemble technique et conventions
├── adr/            # Architecture Decision Records
├── features/       # Documentation par feature
├── onboarding/     # Installation et prise en main
├── api/            # Documentation des API
├── database/       # Schéma, migrations Flyway
├── diagrams/       # Schémas et diagrammes
├── deployment/     # Déploiement et environnements
└── specs/          # Spécifications fonctionnelles
```

- [`docs/`](./docs) — index de la documentation
- [`docker-compose.yml`](./docker-compose.yml) — PostgreSQL local
- [`.ai-context/`](./.ai-context) — contexte condensé pour agents IA (Claude Code, etc.)
- [`CONTRIBUTING.md`](./CONTRIBUTING.md) — conventions de commit et de contribution

## Pour un nouveau projet

1. Renommer le package `com.example.referenceapp`
2. Mettre à jour `pom.xml` (groupId, artifactId, name, description)
3. Vider/adapter `.ai-context/PROJECT_CONTEXT.md` et `CURRENT_STATE.md`
4. Créer le prochain ADR documentant les choix spécifiques au nouveau projet (`docs/adr/`)
5. Supprimer l'exemple `feature/exampleitem` une fois le pattern compris
6. Adapter `docker-compose.yml` (nom DB, ports) si besoin