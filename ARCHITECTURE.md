# Water Watch – Android Architecture & Developer Guide

## 1. Architecture Overview
Water Watch follows **MVVM + Clean Architecture** with unidirectional data flow:

```text
Compose UI (Screens & Reusable Components)
        │  observes StateFlow<UiState>
        ▼
ViewModel (@HiltViewModel)
        │  invokes UseCases / Repositories
        ▼
Domain Layer (Models, Repository Interfaces, UseCases)
        │  implemented by
        ▼
Data Layer (Repositories, Room DAOs/Entities, Retrofit API/DTOs, Mappers)
```

### Package Layout (`com.example.waterwatch`)
- `core/` – Shared wrappers (`Resource`, `UiState`), constants (`Constants`), pure-Kotlin form validation (`FormValidator`).
- `data/local/` – Room database (`WaterWatchDatabase` v2), entities (`UserEntity`, `SupplyScheduleEntity`, `NotificationEntity`, `WaterReportEntity`, `TankerRequestEntity`), DAOs.
- `data/remote/` – Retrofit service interface (`WaterWatchApiService`) and Kotlinx Serialization DTOs (`WaterWatchDtos`).
- `data/mapper/` – Entity ↔ Domain mappers (`DataMappers.kt`).
- `data/repository/` – Offline-first Room-backed repository implementations (`AuthRepositoryImpl`, `UserRepositoryImpl`, `WaterSupplyRepositoryImpl`, `WaterReportRepositoryImpl`, `NotificationRepositoryImpl`) plus isolated development seed (`MockWaterWatchDataSource`).
- `domain/` – Immutable domain models, repository contracts, and single-responsibility use cases (`AuthenticateUserUseCase`, `SubmitWaterReportUseCase`, `RequestTankerUseCase`, `GetWaterSchedulesUseCase`, `GetNotificationsUseCase`, `GetUserProfileUseCase`).
- `di/` – Hilt modules (`AppModule`, `RepositoryModule`) with debug-gated HTTP logging.
- `presentation/theme/` – Centralized Material 3 color schemes, typography, shapes, and design tokens (`WaterWatchDimens`).
- `presentation/components/` – Reusable Compose components (buttons, text fields with clickable overlay support, cards, gauges, badges, dialogs, loading/error/empty views, bottom navigation bar).
- `presentation/navigation/` – Route definitions (`Screen`) and Navigation Compose graph (`WaterWatchNavGraph`).
- `presentation/viewmodel/` – Feature ViewModels + `MainViewModel` (theme & auth state).
- `presentation/screens/` – Splash, Auth (Login, Register, Forgot Password), Dashboard (Home), Schedule, Reports (Outage, Tanker, History), Notifications, Profile (Profile, Edit Profile).

## 2. Figma Design Note
The Figma URL supplied in the prompt returned **HTTP 403** (private / requires authentication or Figma MCP integration) and could not be inspected directly. The app therefore preserves and refines the existing project design system (`presentation/theme/`). Once you export colors, typography, spacing tokens, or frame screenshots from Figma, update `Color.kt`, `Type.kt`, `Shape.kt`, and `Dimens.kt` to match pixel-for-pixel.

## 3. Connecting a Real Backend
Currently, `WaterSupplyRepositoryImpl`, `NotificationRepositoryImpl`, `WaterReportRepositoryImpl`, and `UserRepositoryImpl` persist data locally in **Room** and seed initial records from the clearly isolated `MockWaterWatchDataSource` when tables are empty. `AuthRepositoryImpl` accepts any valid email/password (except `error@example.com`) for local testing.

To connect a real backend:
1. Update `Constants.BASE_URL` (preferably via `BuildConfig` / `local.properties` so secrets are never committed).
2. Add an OkHttp auth interceptor in `AppModule.provideOkHttpClient()` to attach a secure token (stored using EncryptedSharedPreferences / Android Keystore).
3. Inject `WaterWatchApiService` into each `*RepositoryImpl`, fetch remote DTOs, map them to entities, and upsert into Room DAOs while keeping Room as the single source of truth.
4. Remove the `ensureSeeded()` calls from repositories and the mock auth branch from `AuthRepositoryImpl`.
5. Keep `HttpLoggingInterceptor.Level.NONE` in release builds (already gated by `BuildConfig.DEBUG`).

## 4. Build, Run & APK Generation
- **Run in Android Studio**: Open the project, sync Gradle, select an emulator/device (API 24+), and click **Run**.
- **Run unit tests**:
  ```powershell
  .\gradlew.bat :app:testDebugUnitTest
  ```
- **Run Compose UI tests** (requires connected device/emulator):
  ```powershell
  .\gradlew.bat :app:connectedDebugAndroidTest
  ```
- **Generate Debug APK**:
  ```powershell
  .\gradlew.bat :app:assembleDebug
  ```
  Output: `app/build/outputs/apk/debug/app-debug.apk`
- **Generate Release APK** (configure signing in `app/build.gradle.kts` first):
  ```powershell
  .\gradlew.bat :app:assembleRelease
  ```
