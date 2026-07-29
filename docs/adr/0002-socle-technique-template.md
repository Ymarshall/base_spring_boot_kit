# ADR-0002 : Socle technique du template Spring Boot

## Statut
Accepté

## Contexte
Le projet de référence doit fournir un socle prêt à l'emploi, cohérent entre les projets dérivés, sans imposer de choix métier.

## Décision
Le template inclut les dépendances et patterns suivants :

| Besoin | Choix |
|--------|--------|
| API HTTP | Spring Web |
| Validation d'entrée | Bean Validation |
| Sécurité | Spring Security (HTTP Basic en démarrage ; à remplacer via ADR projet) |
| Contrat API | springdoc-openapi (OpenAPI 3 + Swagger UI) |
| Persistance | Spring Data JPA + PostgreSQL |
| Migrations | Flyway (`ddl-auto: validate`) |
| Mapping | MapStruct |
| Boilerplate | Lombok |
| Observabilité | Spring Boot Actuator |

## Alternatives envisagées
- Liquibase à la place de Flyway — écarté pour simplicité SQL versionnée du socle
- ModelMapper / mapping manuel — écarté au profit de MapStruct (typage compile-time)
- Pas de Security par défaut — écarté : mieux forcer un socle sécurisé dès le clone

## Conséquences
### Positives
- Nouveau projet démarre avec les briques usuelles déjà câblées
- Documentation OpenAPI et health checks disponibles immédiatement

### Négatives / compromis acceptés
- HTTP Basic n'est pas adapté à la prod : chaque projet doit documenter son modèle d'auth (nouvel ADR)
- Lombok et MapStruct nécessitent la config des annotation processors Maven

## Date
2026-07-29
