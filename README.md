# Water Watch – Water Supply Tracker

> See [ARCHITECTURE.md](ARCHITECTURE.md) for the current Android architecture, Room/Hilt setup, backend integration steps, and build/test commands.

---

# MASTER PROMPT – WATER WATCH ANDROID APPLICATION DEVELOPMENT

## Project Title
**Water Watch – Water Supply Tracker**

## Role
Act as a Senior Android Developer, UI/UX Engineer, Software Architect, and Full-Stack Mobile Application Developer.

I want you to develop a complete, professional, production-quality Android mobile application frontend based on my existing Figma UI designs.

### 1. Figma Design Reference

Figma Design URL:
https://www.figma.com/design/a9Xq3PN7xNjn84hQdxBq1X/Untitled?m=auto&t=EMmJQyNeCTWmtwO9-6

First, inspect the Figma design carefully.

- Understand all screens, layouts, components, colors, fonts, spacing, icons, and interactions.
- Use the Figma design as the primary source of truth.
- Do not redesign the application from scratch.
- Do not change the existing UI design unnecessarily.
- Reproduce the screens as accurately as possible.
- Maintain consistency across all screens.
- If a design element is unclear, make a reasonable professional decision while preserving the design system.

## 2. Technology Stack

Use the following technologies:

- Platform: Android Mobile Application
- Programming Language: Kotlin
- UI Framework: Jetpack Compose
- Architecture: MVVM (Model–View–ViewModel)
- Architecture Principles: Clean Architecture and SOLID principles
- Navigation: Navigation Compose
- Dependency Injection: Hilt
- Asynchronous Programming: Kotlin Coroutines and Flow
- Networking: Retrofit with OkHttp
- Serialization: Kotlin Serialization
- Local Database: Room Database
- Backend Integration: Firebase or Supabase, depending on the existing project configuration
- State Management: StateFlow and immutable UI state
- Image Loading: Coil
- Build System: Gradle with Kotlin DSL
- Testing: JUnit, MockK, and Compose UI Testing

Use stable, compatible library versions. Avoid unnecessary dependencies.

## 3. MVVM Architecture

Implement a proper MVVM architecture.

Every screen must follow this architecture:

```text
UI (Jetpack Compose)
        ↓
ViewModel
        ↓
UseCase / Repository
        ↓
Data Source
        ↓
API / Database
```

Responsibilities:

### View
- Displays UI based on Figma.
- Observes ViewModel state.
- Sends user interactions to ViewModel.
- Contains no business logic.
- Uses reusable Compose components.

### ViewModel
- Manages UI state.
- Handles user actions.
- Calls use cases or repositories.
- Handles loading, success, and error states.
- Uses StateFlow.
- Must not contain direct UI rendering code.

### Model
- Contains data models.
- Defines entities and DTOs.
- Represents application data.

### Repository
- Provides a clean data access layer.
- Handles API and local database communication.
- Implements data synchronization where needed.
- Supports offline data access when appropriate.

### Use Cases
- Encapsulate business logic.
- Maintain single-responsibility principles.
- Make the application easy to test.

## 4. Professional Project Structure

Create a clean and scalable project structure similar to the following:

```text
app/
│
├── src/main/java/com/waterwatch/
│
├── core/
│   ├── common/
│   ├── constants/
│   ├── utils/
│   ├── network/
│   ├── database/
│   ├── designsystem/
│   ├── components/
│   └── navigation/
│
├── data/
│   ├── local/
│   │   ├── dao/
│   │   ├── entity/
│   │   └── database/
│   │
│   ├── remote/
│   │   ├── api/
│   │   └── dto/
│   │
│   ├── repository/
│   └── mapper/
│
├── domain/
│   ├── model/
│   ├── repository/
│   └── usecase/
│
├── feature/
│   ├── splash/
│   ├── onboarding/
│   ├── authentication/
│   ├── dashboard/
│   ├── waterstatus/
│   ├── schedule/
│   ├── notifications/
│   ├── complaints/
│   ├── profile/
│   └── settings/
│
├── di/
│
└── MainActivity.kt
```

Adapt this structure according to the actual screens present in Figma.

Do not create unnecessary packages or duplicate files.

## 5. Code Reusability

Code reusability is a mandatory requirement.

Create reusable UI components such as:

- CustomButton
- CustomTextField
- CustomTopAppBar
- CustomBottomNavigationBar
- CustomCard
- WaterStatusCard
- SupplyScheduleCard
- NotificationCard
- LoadingIndicator
- ErrorView
- EmptyStateView
- ConfirmationDialog
- CustomProgressIndicator
- ReusableDropdown
- ReusableDatePicker

Requirements:

- Avoid duplicate UI code.
- Use composable functions.
- Use shared typography, colors, spacing, and shapes.
- Create common utility functions.
- Use generic reusable components wherever appropriate.
- Follow the DRY principle.
- Follow SOLID principles.
- Keep functions small and readable.
- Use meaningful naming conventions.
- Avoid giant composable functions.
- Avoid hardcoded values throughout the application.
- Use centralized design tokens and constants.

## 6. Design System

Create a centralized design system based on my Figma designs.

Implement:

- Color palette
- Typography system
- Font sizes
- Font weights
- Spacing system
- Corner radius
- Elevation
- Shadows
- Icon sizes
- Button styles
- Card styles
- Light theme
- Dark theme, if appropriate for the design

Use Material 3 with customized styling.

The design must be consistent and visually professional.

## 7. Screens and Navigation

Implement every screen available in my Figma design.

Potential Water Watch screens include:

- Splash Screen
- Onboarding Screens
- Login Screen
- Registration Screen
- Forgot Password Screen
- OTP Verification Screen
- Home Dashboard
- Water Supply Status
- Water Supply Schedule
- Supply History
- Notifications
- Complaint Registration
- Complaint Tracking
- User Profile
- Edit Profile
- Settings
- Help and Support
- About Application

Important:
The above list is only a feature reference. The actual Figma screens must determine the final screen list.

Implement proper navigation between screens.

Requirements:
- Navigation Compose
- Navigation graph
- Route constants or type-safe routes
- Proper back navigation
- Authentication-based navigation
- Bottom navigation, if shown in Figma
- Deep linking where useful
- No broken navigation
- No placeholder click actions

## 8. Water Watch Functional Features

Implement the frontend and connect it to actual data sources for the following features, if they are included in the Figma design:

### Dashboard
- Display current water supply status.
- Display upcoming supply schedules.
- Display area or locality information.
- Display recent notifications.
- Display supply status indicators.

### Water Supply Tracking
- Show supply availability.
- Show scheduled supply dates and times.
- Show water supply history.
- Show delayed or interrupted supply status.
- Refresh supply information.

### Notifications
- Display water supply announcements.
- Display interruption alerts.
- Display schedule updates.
- Allow users to mark notifications as read.

### Complaint Management
- Register water supply complaints.
- Select complaint categories.
- Submit complaint descriptions.
- Track complaint status.
- Display complaint history.

### User Profile
- View user details.
- Edit user details.
- Update profile information.
- Manage settings.

Do not implement features that conflict with the Figma design. Adapt functionality to the screens provided.

## 9. Backend and Database Integration

The application must support real database integration.

Requirements:

- Connect to the configured backend.
- Use proper repositories.
- Implement authentication where required.
- Store relevant user information.
- Store water supply schedules.
- Store complaints.
- Store notifications.
- Implement proper CRUD operations.
- Handle loading, success, and failure states.
- Support offline caching using Room where appropriate.
- Synchronize local and remote data.
- Avoid hardcoded fake data in the final production flow.

If backend credentials are unavailable:

- Build the complete frontend.
- Create backend interfaces and repository implementations.
- Provide a clearly isolated mock data source for development.
- Document exactly how to connect the real backend.
- Never expose secret keys in source code.
- Do not pretend that mock data is real data.

## 10. UI State Management

Every screen must implement proper UI state handling.

Create states for:

- Loading
- Success
- Error
- Empty
- Offline
- Refreshing

Use sealed classes or sealed interfaces where appropriate.

```kotlin
sealed interface WaterSupplyUiState {
    data object Loading : WaterSupplyUiState

    data class Success(
        val schedules: List<WaterSupplySchedule>
    ) : WaterSupplyUiState

    data class Error(
        val message: String
    ) : WaterSupplyUiState

    data object Empty : WaterSupplyUiState
}
```

Ensure that UI state is reactive and updates automatically when data changes.

## 11. Professional Mobile App Requirements

Implement the following quality standards:

### UI/UX
- Pixel-accurate Figma implementation.
- Responsive layouts for different Android screen sizes.
- Proper spacing and alignment.
- Smooth navigation.
- Consistent visual hierarchy.
- Proper touch target sizes.
- Keyboard handling.
- Scroll behavior.
- Loading indicators.
- Snackbar messages.
- Confirmation dialogs.

### Accessibility
- Content descriptions for icons.
- Accessible color contrast.
- Screen-reader-friendly labels.
- Support for font scaling.
- Avoid tiny clickable elements.

### Security
- Secure authentication.
- Never hardcode API secrets.
- Use secure storage for sensitive tokens.
- Validate user input.
- Use HTTPS.
- Handle unauthorized API responses.
- Avoid logging sensitive information.
- Implement backend authorization rules.

### Performance
- Avoid unnecessary recompositions.
- Use LazyColumn and LazyRow for lists.
- Use stable keys.
- Optimize image loading.
- Use Coroutines for background operations.
- Avoid blocking the main thread.
- Use appropriate caching.

### Error Handling
- Network errors.
- Database errors.
- Invalid input.
- Authentication errors.
- Empty results.
- Session expiration.

Display meaningful error messages to the user.

## 12. Coding Standards

Follow professional Android development standards.

- Use Kotlin idiomatic code.
- Use immutable data classes.
- Use StateFlow.
- Use dependency injection.
- Follow MVVM.
- Follow SOLID principles.
- Follow DRY principles.
- Maintain separation of concerns.
- Avoid tightly coupled classes.
- Avoid global mutable variables.
- Avoid unnecessary singleton objects.
- Avoid deprecated APIs.
- Avoid unnecessary comments.
- Add useful documentation for complex logic.
- Ensure proper package naming.
- Ensure every class has a clear responsibility.

## 13. Testing

Implement testing for important components.

### Unit Testing
- ViewModels
- Use cases
- Repository implementations
- Input validation
- Business logic

### UI Testing
- Navigation
- Login flow
- Dashboard rendering
- Form validation
- Complaint submission flow
- Important user interactions

Use JUnit, MockK, and Compose UI testing tools.

## 14. Antigravity Development Workflow

Follow this development process carefully.

### Phase 1: Analyze
- Inspect my existing project.
- Inspect the Figma design.
- Identify all screens.
- Identify reusable UI components.
- Identify required dependencies.
- Identify backend requirements.
- Prepare the architecture.

### Phase 2: Setup
- Configure Android project.
- Configure Gradle.
- Configure Kotlin.
- Configure Jetpack Compose.
- Configure MVVM.
- Configure Hilt.
- Configure Navigation Compose.
- Configure design system.

### Phase 3: UI Development
- Create reusable components.
- Create theme.
- Implement all Figma screens.
- Match Figma layouts.
- Implement responsive UI.
- Implement navigation.

### Phase 4: Architecture
- Create ViewModels.
- Create repositories.
- Create use cases.
- Create data models.
- Implement state management.
- Implement dependency injection.

### Phase 5: Integration
- Connect APIs.
- Connect database.
- Implement authentication.
- Implement CRUD operations.
- Implement error handling.
- Implement offline behavior.

### Phase 6: Testing
- Compile the application.
- Run unit tests.
- Run UI tests.
- Fix compilation errors.
- Fix navigation errors.
- Fix UI issues.
- Fix runtime crashes.

### Phase 7: Finalization
- Optimize code.
- Remove unused imports.
- Remove duplicate code.
- Improve performance.
- Verify all screens.
- Prepare a working Android application.

## 15. Important Instructions for Antigravity

Do not merely provide code snippets.

Actually create and modify the project files.

Do not stop after creating the dashboard.

Do not generate only static UI screens.

Do not use a single file for the entire application.

Do not ignore MVVM architecture.

Do not duplicate code unnecessarily.

Do not invent Figma screens when the design can be inspected.

Do not leave buttons without functionality.

Do not leave TODOs for essential features.

Do not silently skip compilation errors.

Do not replace my Figma UI with a different design.

If any required information is missing, explain the missing information and use a clearly defined development fallback.

Work incrementally, inspect the generated files, compile the project, and fix errors before moving to the next phase.

## 16. Final Expected Output

I expect the following:

1. Complete Android application frontend.
2. Figma-based UI implementation.
3. Proper MVVM architecture.
4. Clean and scalable project structure.
5. Reusable Compose components.
6. Centralized design system.
7. Functional navigation.
8. ViewModels for each relevant feature.
9. Repository and use case layers.
10. Backend integration structure.
11. Database integration.
12. Authentication implementation, if required.
13. Loading, error, and empty states.
14. Unit tests.
15. UI tests.
16. Successfully compiled Android application.
17. APK generation instructions.
18. Instructions to run the app in Android Studio.
19. Instructions to connect the real backend.
20. Documentation explaining the architecture.

The final application should look like my Figma design and behave like a real professional Android application.
