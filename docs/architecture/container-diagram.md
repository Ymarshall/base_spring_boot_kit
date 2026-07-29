# Diagramme de conteneurs (C4 — niveau 2)

Découpage technique interne de `reference-app` et de ses dépendances runtime.

```mermaid
C4Container
    title Diagramme de conteneurs — reference-app

    Person(user, "Client API", "Appelant REST")

    System_Boundary(app, "reference-app") {
        Container(api, "API Spring Boot", "Java 21, Spring Boot 3.3", "REST, Validation, Security, OpenAPI, Actuator")
        ContainerDb(db_schema, "Schéma applicatif", "Flyway", "Versions de schéma versionnées")
    }

    System_Ext(postgres, "PostgreSQL", "SGBD")
    Container_Ext(swagger, "Swagger UI", "springdoc", "Exploration interactive de l'API")

    Rel(user, api, "HTTPS", "JSON / JWT ou Basic (template)")
    Rel(user, swagger, "HTTPS", "Documentation interactive")
    Rel(swagger, api, "lit", "/v3/api-docs")
    Rel(api, db_schema, "applique au démarrage", "Flyway")
    Rel(api, postgres, "JDBC / JPA", "CRUD")
```

## Conteneurs / composants logiques

| Conteneur | Techno | Responsabilité |
|-----------|--------|----------------|
| API Spring Boot | Web, Security, Validation, JPA, MapStruct, Lombok, Actuator, OpenAPI | Exposition REST, authn/z, métier, mapping |
| Schéma applicatif | Flyway | Migrations SQL versionnées |
| PostgreSQL | SGBD | Stockage durable |

## Flux principaux

1. Le client appelle l'API (endpoints `/api/**`) après authentification.
2. Au démarrage, Flyway applique les migrations manquantes, puis Hibernate valide le schéma (`ddl-auto: validate`).
3. Swagger UI (`/swagger-ui.html`) lit le contrat OpenAPI généré.
4. Actuator expose `health` / `info` (et d'autres endpoints selon config).

Voir aussi : [`package-structure.md`](./package-structure.md), [`sequence-diagrams.md`](./sequence-diagrams.md).
