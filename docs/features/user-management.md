# User Management

> Fichier d'exemple. À adapter pour chaque nouvelle feature (copier ce fichier, renommer, remplacer le contenu).
> Package Java cible illustratif : `com.example.referenceapp.feature.user`

## Objectif

Permettre la gestion du cycle de vie des utilisateurs de l'application : création, consultation, mise à jour du profil et désactivation.

La feature sert de point d'entrée unique pour l'identité applicative (hors fournisseur d'identité externe, documenté ailleurs si OAuth2/OIDC).

## Business Rules

- BR-01 : un utilisateur est identifié de façon unique par son adresse e-mail (insensible à la casse).
- BR-02 : le mot de passe doit contenir au moins 12 caractères ; il n'est jamais renvoyé dans une réponse API.
- BR-03 : un utilisateur nouvellement créé est au statut `ACTIVE`.
- BR-04 : la désactivation (`DISABLED`) est irréversible via cette API ; la réactivation passe par un processus admin hors périmètre.
- BR-05 : seuls les rôles `USER` et `ADMIN` sont autorisés à la création.
- BR-06 : un utilisateur ne peut pas se désactiver lui-même.

## Acceptance Criteria

- [ ] AC-01 : `POST /api/users` avec un payload valide crée un utilisateur et retourne `201` + corps sans mot de passe
- [ ] AC-02 : `POST /api/users` avec un e-mail déjà existant retourne `409`
- [ ] AC-03 : `POST /api/users` avec un mot de passe trop court retourne `400`
- [ ] AC-04 : `GET /api/users/{id}` retourne `200` pour un id existant, `404` sinon
- [ ] AC-05 : `PATCH /api/users/{id}` met à jour le profil autorisé et retourne `200`
- [ ] AC-06 : `POST /api/users/{id}/disable` passe le statut à `DISABLED` et retourne `204`
- [ ] AC-07 : tenter de se désactiver soi-même retourne `403`

## API

Base path : `/api/users`  
Auth : HTTP Basic (socle template) — à remplacer selon ADR projet.

| Méthode | Chemin | Description | Succès |
|---------|--------|-------------|--------|
| `POST` | `/api/users` | Créer un utilisateur | `201` |
| `GET` | `/api/users/{id}` | Consulter un utilisateur | `200` |
| `PATCH` | `/api/users/{id}` | Mettre à jour le profil | `200` |
| `POST` | `/api/users/{id}/disable` | Désactiver un utilisateur | `204` |

### Exemple — création

```http
POST /api/users
Content-Type: application/json

{
  "email": "alice@example.com",
  "password": "correct-horse-battery",
  "displayName": "Alice",
  "role": "USER"
}
```

```json
{
  "id": 42,
  "email": "alice@example.com",
  "displayName": "Alice",
  "role": "USER",
  "status": "ACTIVE"
}
```

Erreurs usuelles : `400` validation, `401` non authentifié, `403` interdit, `404` introuvable, `409` conflit (e-mail).

OpenAPI : `/swagger-ui.html` (tags à aligner sur la feature).

## Risques

| Risque | Impact | Mitigation |
|--------|--------|------------|
| Fuite de mot de passe dans logs / réponses | Élevé | Jamais sérialiser le hash ; audit des logs |
| Enumeration d'e-mails via `409` | Moyen | Message générique ou rate-limiting (ADR sécurité) |
| HTTP Basic insuffisant en prod | Élevé | Remplacer par OAuth2/JWT (nouvel ADR) |
| Couplage fort avec `security` | Moyen | Garder les règles métier dans `feature.user` ; authn dans `security` |

## Diagramme

Création d'un utilisateur (flux nominal) :

```mermaid
sequenceDiagram
    actor Client
    participant Sec as security
    participant Ctrl as UserController
    participant Svc as UserService
    participant Repo as UserRepository
    participant DB as PostgreSQL

    Client->>Sec: POST /api/users (+ auth)
    Sec->>Ctrl: autorisé
    Ctrl->>Ctrl: @Valid CreateUserRequest
    Ctrl->>Svc: create(...)
    Svc->>Svc: BR-01..05 (unicité, rôle, hash)
    alt e-mail déjà pris
        Svc-->>Ctrl: conflit
        Ctrl-->>Client: 409
    else OK
        Svc->>Repo: save(User)
        Repo->>DB: INSERT
        DB-->>Repo: row
        Repo-->>Svc: User
        Svc-->>Ctrl: User
        Ctrl-->>Client: 201 + UserResponse
    end
```
