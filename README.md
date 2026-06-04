# Clean Architecture Demo

An Android application demonstrating **Clean Architecture** with multi-module layering, inspired by [SeerPadRobot](https://github.com/ZionHeZY/Rob) and [BleMsg](https://github.com/ZionHeZY/BleMsg).

## Architecture Overview

```
presentation (Android App)
    ├── Compose UI (MVI)
    └── XML Layout + Material3 (API Demo)
core (DI + Config + Utilities)
domain (Gateway Implementations + Mappers)
data (Remote API + Local DataSources)
model (Entities + Gateway Interfaces + UseCases)
```

## Modules

| Module | Type | Responsibility |
|--------|------|---------------|
| `model` | Pure Kotlin Library | Entities, Gateway interfaces, UseCases, Config interfaces |
| `data` | Android Library | Retrofit API, in-memory data sources, DTOs |
| `domain` | Android Library | Gateway implementations, data mappers, DI Binds |
| `core` | Android Library | Hilt DI modules (Provides), config implementations, utilities |
| `presentation` | Android Application | Compose UI + XML Layout, ViewModels, Navigation |

## Tech Stack

- **UI**: Jetpack Compose + XML Layout with Material3
- **DI**: Hilt (Dagger)
- **Architecture**: MVI (Intent / UiState / ViewEvent / ViewModel)
- **Async**: Kotlin Coroutines + Flow
- **Network**: Retrofit + OkHttp + Gson
- **Build**: buildSrc convention plugins + Version Catalog

## Features

### Compose Version
- Home dashboard showing architecture layers
- Profile management (CRUD)
- Task management (CRUD + status tracking)
- Metric generator (random value tools)

### XML Layout Version
- Material3 designed list screen
- Fetches real data from [JSONPlaceholder](https://jsonplaceholder.typicode.com/) API
- Swipe-to-refresh + FAB
- RecyclerView with Card items

## Clean Architecture Patterns

### Gateway Pattern
- Interfaces defined in `model` module (innermost layer)
- Implementations in `domain` module
- Bound via Hilt DI

### UseCase Pattern
- Business logic encapsulated in UseCase classes
- Input validation and orchestration
- Both simple suspend functions and `FlowUseCase<Output>` base class

### MVI Pattern
- **Intent**: User actions (sealed classes)
- **UiState**: Immutable screen state
- **ViewEvent**: One-time events (navigation, toasts)
- **ViewModel**: `@HiltViewModel` processing intents and emitting state

## API

The XML layout demo uses the free [JSONPlaceholder](https://jsonplaceholder.typicode.com/) API to fetch posts.

## Build

```bash
./gradlew build
```

## License

MIT
