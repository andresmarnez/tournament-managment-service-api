# Copilot Instructions – Tournament Management Service API

## Project Overview
This is a **CEDH (Competitive Commander) tournament management REST API** built with Jakarta EE (Jakarta WS-RS 4.0), Java 17, Maven, Lombok, and Jackson. The base path for all endpoints is `/api/v1`.

## CEDH Commander Scoring Rules
| Outcome | Points |
|---------|--------|
| WIN     | 5      |
| DRAW    | 1      |
| LOSS    | 0      |

Each pod has **exactly 4 players**. Valid pod outcomes:
- 1 winner (5 pts) + 3 losers (0 pts)
- All 4 draw (1 pt each, e.g. time-out)

Scoring constants are centralised in `model/game/ScoringRules.java`.

## Architecture & Package Structure
```
com.andresmarnez.tournamentmanagementserviceapi
├── application/       # JAX-RS Application class (TournamentManagementApplication, @ApplicationPath("/api/v1"))
├── contract/          # Jakarta WS-RS resource interfaces (API contracts)
├── exception/         # Exception hierarchy
├── model/
│   ├── auth/          # TokenPair
│   ├── card/          # Card enums: Color, Type, Supertype, Subtype
│   ├── deck/          # DeckId, Deck
│   ├── game/          # GameOutcome, ScoringRules, PlayerResult
│   ├── pod/           # PodId, PodStatus, Pod
│   ├── round/         # RoundId, RoundStatus, Round
│   ├── standing/      # Standing, TournamentStandings
│   ├── tournament/    # TournamentId, TournamentStatus, TournamentFormat, Tournament
│   └── user/          # UserId, Role (ADMIN/PLAYER), User
├── requests/
│   ├── auth/          # LoginRequest, RegisterRequest, RefreshTokenRequest
│   ├── deck/          # CreateDeckRequest, UpdateDeckRequest
│   ├── pod/           # CreatePodRequest, SubmitPodResultRequest
│   ├── round/         # CreateRoundRequest
│   ├── tournament/    # CreateTournamentRequest, UpdateTournamentRequest
│   └── user/          # UpdateUserRequest
└── security/          # @Secured annotation, AuthenticationFilter (JWT)
```

## API Endpoints Summary

| Resource             | Base Path                                             | Auth |
|----------------------|-------------------------------------------------------|------|
| AuthResource         | /api/v1/auth                                          | none |
| UserResource         | /api/v1/users                                         | JWT  |
| TournamentResource   | /api/v1/tournaments                                   | JWT  |
| RoundResource        | /api/v1/tournaments/{id}/rounds                       | JWT  |
| PodResource          | /api/v1/tournaments/{id}/rounds/{roundId}/pods        | JWT  |
| StandingsResource    | /api/v1/tournaments/{id}/standings                    | JWT  |
| DeckResource         | /api/v1/decks                                         | JWT  |
| CardResource         | /api/v1/cards                                         | none |

## Key Conventions

### Design Patterns
- **Interface-first:** REST resources are defined as interfaces in `contract/`. Implementations go in a separate `impl/` package.
- **Value objects:** Use `CardId`, `UserId`, `TournamentId`, `RoundId`, `PodId`, `DeckId` (all UUID wrappers) — never use raw UUIDs in domain models.
- **DTOs:** `requests/` holds input DTOs. Keep them separate from domain models.
- **Repository pattern:** Add persistence in a `repository/` package.
- **Service layer:** Business logic belongs in a `service/` package, not in resource implementations.

### Authorization
- `@Secured` (no args) — requires any authenticated user.
- `@Secured(Role.ADMIN)` — requires the ADMIN role (tournament organiser).
- `AuthenticationFilter` validates the `Authorization: Bearer <token>` header. Inject a real JWT library (e.g., `com.auth0:java-jwt`) and implement `isValidToken` and `hasRequiredRole`.

### Lombok Usage
- `@Data` for mutable DTOs / requests
- `@Builder` + `@NoArgsConstructor` + `@AllArgsConstructor` for domain models and value objects
- `@Getter` for immutable models

### Validation
Use Jakarta Validation (`@NotNull`, `@Valid`, `@Size`, `@Min`, `@Email`) on domain models and DTOs.

### Exception Handling
Each resource has its own exception class. Use `ErrorType` to categorize: `INTERNAL_ERROR`, `EXTERNAL_ERROR`, `VALIDATION_ERROR`, `INTEGRITY_ERROR`.

### Jackson / JSON
Use `@JsonIgnoreProperties(ignoreUnknown = true)` on DTOs that receive external JSON.

## Card Domain
- **Color** (5): B=BLACK, G=GREEN, R=RED, U=BLUE, W=WHITE
- **Type** (15): CREATURE, INSTANT, SORCERY, ARTIFACT, ENCHANTMENT, LAND, PLANESWALKER, etc.
- **Supertype** (5): BASIC, LEGENDARY, ONGOING, SNOW, WORLD
- **Subtype** (530+): Check the existing enum before adding values.
- `manaCost` is `Map<Color, Integer>`; `colorIdentity` is `Set<Color>`.
- A Commander deck has 1 commander (or 2 for partners): validated via `@Size(min=1, max=2)` on `commanderIds`.

## Build
```bash
mvn clean install
mvn compile
```
