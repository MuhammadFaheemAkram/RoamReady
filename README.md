# RoamReady

RoamReady is a production-inspired, offline-first Android travel guide built as a portfolio and learning project. The finished app will let travelers browse cached cities and places, save destinations, build an itinerary, and understand exactly when their local data was synchronized.

## Project status

Phase 5 is complete: offline itinerary planning and a full Sync Center now sit alongside the Room-driven Explore, City Detail, Places, and Saved flows. Manual sync, cache diagnostics, sync logs, visited tracking, and protected cache clearing are working end to end.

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
- Room and DataStore Preferences
- Fake Retrofit-style API and network monitor abstractions
- WorkManager in a later phase if background sync adds clear value
- JUnit, Turbine, and AndroidX test tooling

## Current architecture

Every repository observation comes from Room or DataStore. Refresh operations check the network abstraction, fetch DTOs from `TravelApiService`, map them to entities, and write them inside Room transactions. The fake API never exposes data to a screen.

Saved places and itinerary entries store denormalized snapshots. This deliberate local ownership means a normal cache clear can evict remotely sourced city/place rows without deleting the user's offline data.

Room schema history is exported under `app/schemas` for migration review.

## Current navigation

The app has five top-level destinations: Explore, Saved, Itinerary, Sync Center, and Settings. `CityDetail/{cityId}` and `Places/{cityId}` are nested detail routes with back navigation.

Explore, City Detail, Places, Saved, Itinerary, and Sync Center are fully state-driven. Settings intentionally remains a phase placeholder until its DataStore-backed controls are completed.

## Package direction

Code lives under `com.example.roamready` and is separated by responsibility: `core` owns shared platform infrastructure, `data` owns DTO mapping and repository implementations, `domain` owns models and contracts, `feature` owns screen entry points, and `di` assembles the runtime graph.

## Build

Open the project in a current Android Studio version with JDK 11 or newer, then run:

```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
./gradlew :app:connectedDebugAndroidTest
```

## Roadmap

1. Foundation
2. Core data and offline infrastructure
3. Explore and city details
4. Places and saved places
5. Itinerary and Sync Center
6. Settings, final documentation, and CI

Detailed phase notes live in [`docs/PHASE_1_SUMMARY.md`](docs/PHASE_1_SUMMARY.md), [`docs/PHASE_2_SUMMARY.md`](docs/PHASE_2_SUMMARY.md), [`docs/PHASE_3_SUMMARY.md`](docs/PHASE_3_SUMMARY.md), [`docs/PHASE_4_SUMMARY.md`](docs/PHASE_4_SUMMARY.md), and [`docs/PHASE_5_SUMMARY.md`](docs/PHASE_5_SUMMARY.md).

## License

A repository license will be finalized with the Phase 6 open-source documentation bundle.
