# Installation et environnement local

## Prérequis

- JDK 21
- Docker (PostgreSQL local + Testcontainers)
- Le wrapper Maven `./mvnw` est fourni (pas besoin d'installer Maven globalement)

## 1. Démarrer PostgreSQL

```bash
docker compose up -d
```

Vérifier : `docker compose ps` (service `postgres` healthy).

Arrêt : `docker compose down` (conserve les données). Reset complet : `docker compose down -v`.

## 2. Lancer l'application

```bash
./mvnw spring-boot:run
```

Profil par défaut : `dev` (`application-dev.yml`).

## Variables d'environnement

| Variable       | Description             | Défaut (dev)                                     |
|----------------|--------------------------|---------------------------------------------------|
| `DB_URL`       | URL JDBC de la base      | `jdbc:postgresql://localhost:5432/referenceapp`    |
| `DB_USERNAME`  | Utilisateur DB           | `postgres`                                         |
| `DB_PASSWORD`  | Mot de passe DB          | `postgres`                                         |
| `APP_USER`     | Utilisateur HTTP Basic   | `user`                                             |
| `APP_PASSWORD` | Mot de passe HTTP Basic  | `password`                                         |
| `SERVER_PORT`  | Port HTTP                | `8080`                                             |

- Swagger UI : `http://localhost:8080/swagger-ui.html` (public)
- Health : `http://localhost:8080/actuator/health` (public)
- Endpoints `/api/**` : authentification Basic requise

Détail schéma / migrations : [`../database/README.md`](../database/README.md).

## Tests

```bash
./mvnw test      # unitaires
./mvnw verify    # unitaires + intégration (Testcontainers, Docker requis)
```
