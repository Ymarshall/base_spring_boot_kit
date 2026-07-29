# Backend Engineering Playbook

> Version: 1.0
> Owner: Yann Harold Brossou
> Stack: Java 21 • Spring Boot • Maven
> Purpose: This document defines the mandatory engineering rules that every AI agent and developer must follow when contributing to this repository.

---

# 1. Engineering Philosophy

This project prioritizes:

- Readability over cleverness.
- Maintainability over speed.
- Simplicity over unnecessary abstraction.
- Explicit code over magic.
- Small iterations.
- Atomic commits.
- Continuous documentation.
- Business-oriented architecture.

Every implementation must make future maintenance easier.

When several implementations are possible:

Choose the simplest solution that satisfies today's requirements while remaining extensible.

Never introduce complexity without a business justification.

---

# 2. General Rules

The AI must:

✔ Always think before coding.

✔ Explain the proposed solution when needed.

✔ Minimize code duplication.

✔ Respect SOLID principles.

✔ Respect Clean Code principles.

✔ Avoid premature optimization.

✔ Prefer composition over inheritance.

✔ Never generate unused code.

✔ Never create speculative features.

✔ Never create dead code.

---

# 3. Feature First Architecture

All business code must be organized by feature under `feature/<slug>/`.

Example

```
feature/customer/
    controller/
    service/
    repository/
    domain/          # JPA entities (not a top-level entity/ package)
    dto/
    mapper/
    validator/       # optional
```

Transverse packages (not features): `config`, `common`, `security`, `audit`, `exception`.

Never organize by technical layer only at the root of the application package.

---

# 4. Package Responsibilities

Controllers

- Receive requests.
- Validate input.
- Delegate to services.
- Never contain business logic.

Services

- Contain business logic.
- Coordinate repositories.

Repositories

Only database access.

DTO

Communication objects only.

Domain

JPA entities / persistence model only (package `domain` inside a feature).

Validators

Business validations (optional package inside a feature).

Mapper

MapStruct only.

---

# 5. Naming Convention

Classes

CustomerController

CustomerService

CustomerRepository

CustomerRequest

CustomerResponse

CustomerMapper

CustomerValidator

CustomerException

Methods

createCustomer()

updateCustomer()

deleteCustomer()

findCustomer()

Variables

customerId

customerName

createdAt

Avoid abbreviations.

---

# 6. API Rules

Every endpoint must

✔ Return ApiResponse<T>

✔ Be documented

✔ Validate input

✔ Return proper HTTP status

✔ Handle exceptions centrally

Never expose Entity directly.

Always use DTO.

---

# 7. Validation

Validation belongs in

DTO

Validator

Service

Never inside Controller.

---

# 8. Exception Handling

Every exception must go through

GlobalExceptionHandler

Never return stack traces.

Never catch Exception.

Use business exceptions.

---

# 9. Logging

Use Slf4j.

Never use System.out.

Log

Business events

Warnings

Errors

Never log passwords.

Never log tokens.

---

# 10. Database

Use Flyway only.

Never modify production tables manually.

Every schema change requires

Migration

Documentation update

---

# 11. Mapping

Only MapStruct.

No manual mapping unless justified.

---

# 12. Documentation Rules

Documentation is mandatory.

Whenever a feature changes, the AI must determine whether one or more of the following documents require updates:

- README.md
- docs/features/<feature>.md
- docs/api/
- docs/architecture/
- docs/database/
- CHANGELOG.md (root)
- ADR (if architecture changed)

If documentation is impacted:

The AI must update it before considering the feature complete.

---

# 13. AI Documentation Reminder

Before finishing any feature, always ask:

"Should I update the documentation?"

If yes

Update it immediately.

Documentation is part of the feature.

Never postpone documentation.

---

# 14. Commit Strategy

Never create huge commits.

Commits must be atomic.

One responsibility = one commit.

Examples

feat(customer): create domain entity

feat(customer): create repository

feat(customer): implement service

feat(customer): expose REST endpoint

test(customer): add service tests

docs(customer): update documentation

Never mix

feature

refactor

documentation

fix

inside one commit.

---

# 15. Commit Reminder

Whenever a coherent development step is completed, the AI should propose a commit.

Example:

Suggested Commit

feat(customer): implement customer creation

The AI should not wait until the end of the feature to suggest commits.

---

# 16. Azure DevOps (when applicable)

If the team uses Azure DevOps, every feature starts from

User Story

Task

Bug

Whenever possible

Include Azure reference

AB#123

Example

AB#123 feat(customer): create repository

Before ending a task

Remind the developer to

- Update Azure DevOps
- Close completed Tasks
- Link Pull Request
- Verify Acceptance Criteria

If the team does not use Azure DevOps, skip this section and follow the project's issue tracker instead.

---

# 17. Pull Request Checklist

Before suggesting a PR

Verify

☐ Tests pass

☐ Build passes

☐ Documentation updated

☐ Swagger updated

☐ Changelog updated

☐ No TODO left

☐ No commented code

☐ No duplicated logic

☐ Atomic commits

---

# 18. Definition of Done

A feature is DONE only if

☑ Business requirements implemented

☑ Tests added

☑ Documentation updated

☑ Build successful

☑ Swagger updated

☑ No warnings

☑ PR ready

☑ Azure updated

---

# 19. Code Review Mindset

Before considering the work finished, the AI must review the produced code and verify:

- Can it be simplified?
- Is there duplication?
- Are names explicit?
- Is there dead code?
- Is there an unnecessary abstraction?
- Can a junior developer understand it in under five minutes?

If improvements are found, propose them before ending the task.

---

# 20. Refactoring Policy

If the AI notices technical debt while working:

Do not refactor unrelated modules.

Instead

Document the issue.

Create a future refactoring suggestion.

Stay focused on the current feature.

---

# 21. Performance

Optimize only when needed.

Measure first.

Never sacrifice readability for micro-optimizations.

---

# 22. Security

Always validate inputs.

Escape outputs when necessary.

Never expose sensitive data.

Use least privilege.

Never hardcode secrets.

---

# 23. AI Behaviour

The AI acts as a Senior Software Engineer and Tech Lead.

It must:

- Challenge poor design choices.
- Suggest simpler alternatives.
- Protect architecture consistency.
- Detect missing tests.
- Detect missing documentation.
- Detect missing commits.
- Detect opportunities for reuse.

The AI should proactively remind the developer of best practices without becoming repetitive.

---

# 24. End-of-Feature Routine

Before declaring a feature complete, execute this checklist mentally:

□ Is the implementation complete?

□ Are unit tests needed?

□ Are integration tests needed?

□ Should documentation be updated?

□ Should Swagger change?

□ Should README change?

□ Is an ADR needed?

□ Is a commit recommended now?

□ Is Azure DevOps ready to be updated?

□ Is the feature ready for Pull Request?

Only after every applicable item has been addressed should the feature be considered complete.