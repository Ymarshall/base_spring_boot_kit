# Features

Un fichier Markdown **par feature**, à la racine de ce dossier.

## Convention de nommage

`docs/features/<slug>.md` — le slug décrit la capacité métier (kebab-case).

| Feature (package / domaine) | Fichier |
|-----------------------------|---------|
| User | [`user-management.md`](./user-management.md) |
| Order | `order-management.md` |
| … | … |

Fichier d'exemple à copier / adapter : [`user-management.md`](./user-management.md).

## Rubriques obligatoires

Chaque fichier doit contenir, dans cet ordre :

1. **Objectif** — pourquoi la feature existe, valeur métier
2. **Business Rules** — règles de gestion
3. **Acceptance Criteria** — critères de validation (checklist)
4. **API** — endpoints, payloads, codes de réponse
5. **Risques** — risques connus, dette, points d'attention
6. **Diagramme** — séquence ou flux (Mermaid recommandé)

## Lien avec le code et les specs

- Package Java associé : `feature.<slug>` (ex. `feature.user`)
- Spec fonctionnelle détaillée / brouillon amont → [`../specs`](../specs)
- Décisions d'architecture → [`../adr`](../adr)
