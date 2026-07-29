# Instructions pour l'agent IA

## Ordre de lecture recommandé en début de session
1. `.ai-context/PROJECT_CONTEXT.md` (toujours)
2. `.ai-context/CURRENT_STATE.md` (toujours)
3. `.ai-context/backend_engineering_playbook.md` (toujours) — **source de vérité** pour commits, manière de coder, architecture, tests, documentation
4. Uniquement si pertinent pour la tâche : `docs/` (architecture, specs, adr, features…), ciblé selon le besoin

Ne pas lire tout `docs/` ou tout `docs/adr/` systématiquement — cibler selon la tâche demandée (voir table dans `PROJECT_CONTEXT.md`).

## Backend Engineering Playbook

Le fichier [`.ai-context/backend_engineering_playbook.md`](./backend_engineering_playbook.md) concentre les règles d'ingénierie obligatoires :

- philosophie et règles générales
- architecture (feature-first, packages)
- conventions de code
- commits atomiques et workflow Git
- tests, documentation, ADR

En cas de doute sur *comment* coder, committer ou structurer → lire / appliquer le playbook **avant** d'implémenter. Ne pas inventer de conventions alternatives.

## En fin de session
Si un changement significatif a été fait (nouvelle feature, décision d'architecture, dette technique introduite), proposer une mise à jour de `.ai-context/CURRENT_STATE.md`.

## Décisions d'architecture
Si la tâche implique un choix structurant (nouvelle dépendance majeure, changement de pattern), proposer la création d'un ADR avant d'implémenter, pas après — conformément au playbook et à `docs/adr/`.
