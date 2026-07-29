# Architecture Decision Records (ADR)

Un ADR documente **une décision d'architecture structurante**, son contexte et ses conséquences — pas les détails d'implémentation quotidiens.

## Quand créer un ADR ?

- Choix d'une technologie/librairie majeure (base de données, message broker, framework de test...)
- Choix d'un pattern d'architecture (event-driven, CQRS, monolithe modulaire...)
- Décision impactant plusieurs équipes ou difficile à revenir en arrière

## Process

1. Copier [`template.md`](./template.md) vers `docs/adr/000X-titre-court.md`
2. Statut initial : `Proposé`
3. Après revue/décision : `Accepté` ou `Rejeté`
4. Une décision remplacée reste dans l'historique avec le statut `Remplacé par ADR-000Y` (on ne supprime jamais un ADR)

## Index

| ADR | Titre | Statut |
|-----|-------|--------|
| [0001](./0001-record-architecture-decisions.md) | Utiliser des ADR pour documenter les décisions | Accepté |
| [0002](./0002-socle-technique-template.md) | Socle technique du template Spring Boot | Accepté |
| [0003](./0003-organisation-packages-par-feature.md) | Organisation des packages par feature | Accepté |
