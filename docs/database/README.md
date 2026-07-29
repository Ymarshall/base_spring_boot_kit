# Base de données

Schéma géré **uniquement par Flyway**. Hibernate reste en `ddl-auto: validate`.

## Local

```bash
docker compose up -d
```

Connexion par défaut (profil `dev`) :

| Paramètre | Valeur |
|-----------|--------|
| Host | `localhost:5432` |
| Database | `referenceapp` |
| User / password | `postgres` / `postgres` |
| JDBC | `jdbc:postgresql://localhost:5432/referenceapp` |

Voir aussi [`../onboarding/setup.md`](../onboarding/setup.md).

## Migrations

Emplacement : `src/main/resources/db/migration/`

Convention Flyway : `V<version>__<description>.sql` — ex. `V1__create_example_item.sql`.

| Version | Fichier | Description |
|---------|---------|-------------|
| 1 | `V1__create_example_item.sql` | Table d'exemple `example_item` (à supprimer / remplacer pour un vrai projet) |

Toute évolution de schéma = **nouvelle migration** + mise à jour de ce fichier + éventuelle doc feature.

## Règles

- Ne jamais modifier une migration déjà appliquée en environnement partagé
- Ne jamais créer/modifier le schéma à la main en prod
- Documenter l'impact métier dans `docs/features/<slug>.md` si pertinent
