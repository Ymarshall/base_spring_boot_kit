# ADR-0003 : Organisation des packages par feature

## Statut
Accepté

## Contexte
Une organisation purement en couches globales (`controller/`, `service/`, …) devient difficile à naviguer dès que plusieurs domaines métier coexistent. Le template doit guider vers une structure scalable.

## Décision
Le code applicatif est organisé ainsi :

| Package | Rôle |
|---------|------|
| `config` | Configuration Spring transverse (hors sécurité) |
| `common` | Code partagé entre features |
| `security` | Authentification / autorisation |
| `audit` | Traçabilité des actions |
| `exception` | Exceptions et handler HTTP global |
| `feature.<slug>` | Module vertical d'une capacité métier (couches internes) |

Les features ne se référencent pas entre elles ; le partage passe par `common` (ou un ADR si un module partagé plus riche est nécessaire).

## Alternatives envisagées
- Couches globales uniquement — écarté : mauvaise scalabilité multi-domaines
- Hexagonal strict (ports/adapters) — écarté pour le template : plus verbeux ; possible via ADR projet

## Conséquences
### Positives
- Localisation rapide du code d'une feature
- Limites claires entre socle et métier

### Négatives / compromis acceptés
- Discipline requise pour ne pas coupler les features entre elles

## Date
2026-07-29
