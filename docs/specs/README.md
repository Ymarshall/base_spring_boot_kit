# Spécifications fonctionnelles

Chaque feature significative doit avoir une spec **avant** son implémentation (ou a minima en parallèle).
Utiliser [`templates/feature-spec-template.md`](./templates/feature-spec-template.md) comme point de départ.

## Convention de nommage

`docs/specs/<numero>-<slug>.md` — ex. `docs/specs/0001-creation-commande.md`

## Objectif d'une spec

- Décrire le besoin métier et les règles de gestion, pas l'implémentation technique
- Servir de référence lors de la revue de code ("est-ce conforme à la spec ?")
- Servir de contexte rapide pour un agent IA qui doit comprendre le "pourquoi" d'une feature

La documentation vivante d'une feature (objectif, BR, API, risques, diagramme) → [`../features`](../features) — ex. [`user-management.md`](../features/user-management.md).
Les décisions d'architecture associées → [`../adr`](../adr).
