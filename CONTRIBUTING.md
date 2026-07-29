# Guide de contribution

## Commits atomiques

Un commit = **un changement logique, cohérent et testable**. Ne jamais mélanger un refactor et une nouvelle feature dans le même commit.

### Format (Conventional Commits)

```
<type>(<scope>): <description courte à l'impératif>

[corps optionnel : pourquoi ce changement, pas juste le quoi]

[footer optionnel : Refs #123, BREAKING CHANGE: ...]
```

**Types autorisés** : `feat`, `fix`, `refactor`, `test`, `docs`, `chore`, `perf`, `style`, `build`, `ci`

**Exemples**
```
feat(order): ajoute la validation du montant minimum de commande
fix(auth): corrige l'expiration prématurée du refresh token
refactor(pricing): extrait le calcul de remise dans PricingService
docs(adr): ajoute ADR-0004 sur le choix de PostgreSQL
```

### Règles pratiques
- Un commit doit pouvoir être **reverté seul** sans casser le build
- Le code doit compiler et les tests doivent passer à **chaque commit**, pas seulement à la fin de la branche
- Préférer plusieurs petits commits à un gros commit "WIP final"
- Utiliser `git add -p` pour ne stager que les changements pertinents

Un template de message est fourni : configurez-le avec
```bash
git config commit.template .gitmessage
```

## Branches

- `main` : toujours déployable
- `feature/<courte-description>`, `fix/<courte-description>`
- Une PR = une feature/fix cohérent, pas un fourre-tout

## Avant d'ouvrir une PR

- [ ] `./mvnw verify` passe (tests unitaires + intégration)
- [ ] Documentation mise à jour si le comportement change (`docs/` : features, specs, adr, database… si pertinent)
- [ ] `.ai-context/CURRENT_STATE.md` mis à jour si l'état du projet change significativement

## Revue de code

- Vérifier la cohérence avec les ADR existants avant de challenger un choix d'architecture déjà tranché
- Toute remise en cause d'une décision actée doit passer par un nouvel ADR
