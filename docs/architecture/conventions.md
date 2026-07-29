# Conventions de code

## Nommage

- Packages : `com.example.<projet>.(config|common|security|audit|exception|feature.<slug>.<couche>)`
- Classes : `PascalCase`, suffixe explicite selon le rôle (`OrderController`, `OrderService`, `OrderRepository`, `OrderMapper`)
- DTO : suffixe `Request` / `Response` (`CreateOrderRequest`, `OrderResponse`)
- Tests : `<ClasseTestee>Test` (unitaire) / `<ClasseTestee>IT` (intégration)

## Règles générales

- Pas de logique métier dans les controllers
- Les services ne retournent jamais d'entités JPA directement à l'API → toujours passer par un DTO/mapper MapStruct
- Injection par constructeur uniquement (pas de `@Autowired` sur les champs)
- Schéma DB géré uniquement par Flyway (`ddl-auto: validate`)
- Une feature ne dépend pas d'une autre feature (extraire vers `common` si partage nécessaire)
- Un test unitaire par cas métier significatif (nominal + limites + erreurs)

## Structure d'une feature

Pour une feature "Order" :

```
feature/order/
├── controller/OrderController.java
├── service/OrderService.java
├── repository/OrderRepository.java
├── domain/Order.java
├── dto/CreateOrderRequest.java
├── dto/OrderResponse.java
└── mapper/OrderMapper.java
```

## Packages transverses

| Package | Contenu |
|---------|---------|
| `config` | Beans Spring non liés à la sécurité (OpenAPI, …) |
| `common` | Code partagé entre features |
| `security` | SecurityFilterChain, authn/z |
| `audit` | Traçabilité des actions |
| `exception` | Exceptions + handler global |

## Commits

Voir [`../../CONTRIBUTING.md`](../../CONTRIBUTING.md).
