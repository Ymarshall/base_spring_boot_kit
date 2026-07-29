# API

Documentation des contrats d'API.

- Swagger UI : `/swagger-ui.html` (public)
- OpenAPI JSON : `/v3/api-docs`
- Les endpoints métier (`/api/**`) sont protégés (HTTP Basic par défaut — voir `SecurityConfig`)

La configuration OpenAPI se trouve dans `com.example.referenceapp.config.OpenApiConfig`.
La sécurité se trouve dans `com.example.referenceapp.security.SecurityConfig`.
