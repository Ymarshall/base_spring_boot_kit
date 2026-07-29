# Diagrammes de séquence

Scénarios nominaux du socle (exemple `ExampleItem`). À adapter / compléter par feature.

## Création d'une ressource

```mermaid
sequenceDiagram
    actor Client
    participant Security as Spring Security
    participant Ctrl as ExampleItemController
    participant Mapper as ExampleItemMapper
    participant Svc as ExampleItemService
    participant Repo as ExampleItemRepository
    participant DB as PostgreSQL

    Client->>Security: POST /api/example-items (+ auth)
    Security->>Ctrl: requête autorisée
    Ctrl->>Ctrl: @Valid CreateExampleItemRequest
    Ctrl->>Svc: create(label)
    Svc->>Repo: save(ExampleItem)
    Repo->>DB: INSERT
    DB-->>Repo: row
    Repo-->>Svc: ExampleItem
    Svc-->>Ctrl: ExampleItem
    Ctrl->>Mapper: toResponse(item)
    Mapper-->>Ctrl: ExampleItemResponse
    Ctrl-->>Client: 201 Created + body
```

## Lecture d'une ressource

```mermaid
sequenceDiagram
    actor Client
    participant Security as Spring Security
    participant Ctrl as ExampleItemController
    participant Mapper as ExampleItemMapper
    participant Svc as ExampleItemService
    participant Repo as ExampleItemRepository
    participant DB as PostgreSQL

    Client->>Security: GET /api/example-items/{id} (+ auth)
    Security->>Ctrl: requête autorisée
    Ctrl->>Svc: getById(id)
    Svc->>Repo: findById(id)
    Repo->>DB: SELECT
    alt trouvé
        DB-->>Repo: row
        Repo-->>Svc: ExampleItem
        Svc-->>Ctrl: ExampleItem
        Ctrl->>Mapper: toResponse(item)
        Mapper-->>Ctrl: ExampleItemResponse
        Ctrl-->>Client: 200 OK + body
    else introuvable
        Svc-->>Ctrl: ResourceNotFoundException
        Ctrl-->>Client: 404 (via GlobalExceptionHandler)
    end
```

## Démarrage applicatif (migrations)

```mermaid
sequenceDiagram
    participant Boot as Spring Boot
    participant Flyway
    participant DB as PostgreSQL
    participant JPA as Hibernate (validate)

    Boot->>Flyway: migrate()
    Flyway->>DB: appliquer V* manquantes
    DB-->>Flyway: OK
    Flyway-->>Boot: schéma à jour
    Boot->>JPA: valider mapping vs schéma
    JPA-->>Boot: OK → contexte prêt
```

Voir aussi : [`overview.md`](./overview.md).
