# Déploiement

## Local (développement)

```bash
docker compose up -d          # PostgreSQL
./mvnw spring-boot:run        # profil dev
```

Voir [`../onboarding/setup.md`](../onboarding/setup.md) et [`../database/README.md`](../database/README.md).

## Profils Spring

| Profil | Usage |
|--------|--------|
| `dev` | Local (défaut) |
| `test` | Tests automatisés |
| `prod` | Production — secrets via variables d'environnement uniquement |

## Production

À compléter selon l'infrastructure cible (image Docker applicative, Kubernetes, CI/CD, secrets manager, etc.).

Rappels socle :

- Ne jamais committer de secrets
- Schéma uniquement via Flyway
- Remplacer HTTP Basic par le modèle d'auth du projet (nouvel ADR)
