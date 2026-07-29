# ADR-0001 : Utiliser des ADR pour documenter les décisions d'architecture

## Statut
Accepté

## Contexte
Les décisions d'architecture importantes se perdent souvent avec le temps ou l'arrivée de nouveaux développeurs, qui remettent en question des choix déjà tranchés faute de contexte.

## Décision
Toute décision d'architecture structurante est documentée sous forme d'ADR dans le dossier `docs/adr/`, suivant le format Michael Nygard.

## Alternatives envisagées
- Documentation uniquement dans le wiki d'équipe — écarté car dissocié du code et rarement à jour
- Pas de documentation formelle — écarté, cause principale de la perte de contexte historique

## Conséquences
### Positives
- Historique des décisions versionné avec le code
- Onboarding plus rapide pour un nouveau développeur ou un agent IA

### Négatives / compromis acceptés
- Discipline requise pour créer un ADR au bon moment (ni trop tôt, ni trop tard)

## Date
2026-07-29
