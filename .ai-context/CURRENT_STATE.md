# État actuel du projet

> À tenir à jour à chaque évolution significative (par un humain ou par l'agent en fin de session).
> Sert à éviter à un agent de redécouvrir l'état du projet en relisant tout le code.

## Dernière mise à jour
2026-07-29

## Features implémentées
- (aucune métier — squelette + exemple `feature/exampleitem`)

## En cours
- (rien pour l'instant)

## Dette technique connue
- Auth HTTP Basic uniquement (à remplacer par projet via ADR)
- Packages `audit` / `common` encore vides (placeholders)

## Prochaines étapes prévues
- (à définir selon le projet réel dérivé de ce template)

## Notes
- Socle : Web, Validation, Security, OpenAPI, JPA, Flyway, MapStruct, Lombok, Actuator (ADR-0002).
- Packages feature-first (ADR-0003).
- Maven Wrapper (`./mvnw`), `docker-compose.yml` (Postgres 16), `docs/database/`.
- Playbook aligné (`domain` au lieu de `entity`, CHANGELOG racine, Azure DevOps optionnel).
