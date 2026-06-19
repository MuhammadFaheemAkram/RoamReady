# RoamReady

RoamReady is a production-inspired, offline-first Android travel guide built as a portfolio and learning project. The finished app will let travelers browse cached cities and places, save destinations, build an itinerary, and understand exactly when their local data was synchronized.

## Project status

Phase 1 is complete: the Android application foundation, Hilt entry points, Material 3 theme, Navigation Compose graph, five-tab bottom navigation, and placeholder feature screens are in place. Data and offline behavior begin in Phase 2.

## Why offline-first?

Travel apps are most valuable when connectivity is weak, expensive, or unavailable. RoamReady is designed around Room as the single source of truth: screens will observe database `Flow`s, while remote synchronization writes into Room and never drives the UI directly.

```text
Compose UI <- StateFlow <- ViewModel <- Use case <- Repository <- Room Flow
                                                        ^
                                                        |
                                                Fake API + sync
```

## Planned features

- Cached city and place browsing
- Search and category filters
- Saved places and offline itinerary management
- Explicit fresh, stale, expired, and empty cache states
- Network monitoring, manual refresh, and sync diagnostics
- DataStore-backed theme and cache preferences
- Unit, Flow, Room, ViewModel, and Compose UI tests

## Tech stack

- Kotlin and Coroutines
- Jetpack Compose with Material 3
- MVVM with clean architecture-inspired layers
- Hilt dependency injection
- Navigation Compose
- Room, DataStore, and WorkManager in later phases
- JUnit, Turbine, and AndroidX test tooling

## Current navigation

The app has five top-level destinations: Explore, Saved, Itinerary, Sync Center, and Settings. `CityDetail/{cityId}` and `Places/{cityId}` are nested detail routes with back navigation.

## Package direction

Code lives under `com.example.roamready` and grows by responsibility: `core`, `data`, `domain`, `feature`, and `di`. Phase 1 establishes `core/designsystem`, `core/navigation`, and the seven feature packages without prematurely adding empty data abstractions.

## Build

Open the project in a current Android Studio version with JDK 11 or newer, then run:

```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
```

## Roadmap

1. Foundation
2. Core data and offline infrastructure
3. Explore and city details
4. Places and saved places
5. Itinerary and Sync Center
6. Settings, final documentation, and CI

Detailed phase notes live in [`docs/PHASE_1_SUMMARY.md`](docs/PHASE_1_SUMMARY.md).

## License

A repository license will be finalized with the Phase 6 open-source documentation bundle.
