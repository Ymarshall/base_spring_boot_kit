# Structure des packages

Organisation **par feature** sous `com.example.referenceapp` (à renommer pour un nouveau projet), avec des packages transverses pour le socle.

```
com.example.referenceapp/
├── ReferenceAppApplication.java
├── config/       # Config Spring transverse (OpenAPI, beans techniques)
├── common/       # Utilitaires et types partagés entre features
├── security/     # Authentification / autorisation (SecurityConfig, …)
├── audit/        # Traçabilité des actions (à compléter selon le projet)
├── exception/    # Exceptions métier + GlobalExceptionHandler
└── feature/      # Modules métier (un sous-package par feature)
    └── exampleitem/
        ├── controller/
        ├── service/
        ├── repository/
        ├── domain/
        ├── dto/
        └── mapper/
```

```mermaid
flowchart TB
  subgraph transverse [Socle transverse]
    CFG[config]
    SEC[security]
    COM[common]
    AUD[audit]
    EX[exception]
  end
  subgraph features [feature]
    F1[exampleitem]
    F2["…autres features"]
  end
  SEC --> F1
  EX --> F1
  COM -.-> F1
  AUD -.-> F1
  CFG -.-> SEC
  F1 --> F1
```

## Règles de dépendance

| Depuis | Peut dépendre de | Ne doit pas dépendre de |
|--------|------------------|-------------------------|
| `feature.*` | `common`, `exception`, `audit` (si besoin) | autre `feature.*` (éviter le couplage inter-features) |
| `feature.*.controller` | `service`, `dto`, `mapper` de **sa** feature | `repository` / `domain` directement (hors mapping) |
| `feature.*.service` | `repository`, `domain` de **sa** feature, `exception` | `controller`, `dto` |
| `security` / `config` | Spring / libs, éventuellement `common` | logique métier d'une feature |
| `common` | libs utilitaires | `feature.*`, `security` |

Les controllers reçoivent/renvoient uniquement des DTO. Les entités JPA restent dans `feature.<slug>.domain`.

## Socle technique (dépendances)

| Besoin | Dépendance |
|--------|------------|
| HTTP REST | Spring Web |
| Validation d'entrée | Validation (`jakarta.validation`) |
| Authentification / autorisation | Security |
| Contrat API | OpenAPI (springdoc) |
| ORM | JPA (Spring Data JPA) |
| Migrations | Flyway |
| Mapping Domain ↔ DTO | MapStruct |
| Boilerplate | Lombok |
| Observabilité runtime | Actuator |

Détail des conventions de nommage : [`conventions.md`](./conventions.md).
