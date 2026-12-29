# Recipe App

A modern Android application built with **Kotlin** and **Jetpack Compose** that fetches and displays recipes from a remote REST API using **Ktor**. The project follows clean architecture principles with a clear separation between data, domain, and presentation layers.

---

## Features

- **Home Screen** — Browse recipes organized by categories with custom recipe cards, headers, and section titles.
- **Recipe Detail Screen** — View detailed recipe information including stats, info chips, and structured detail sections.
- **Navigation** — Smooth type-safe navigation between screens using Jetpack Compose Navigation (`RecipeNavHost`).
- **State Handling** — Dedicated reusable UI components for loading states (`LoadingIndicator`) and error handling (`ErrorMessage`).
- **Modern UI** — Material 3 theming with custom colors, typography, and edge-to-edge layout support.

---

## Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (Material 3)
- **Architecture:** MVVM + Clean Architecture (Data / Domain / Presentation)
- **Networking:** Ktor Client
- **Navigation:** Navigation Compose
- **Build System:** Gradle (Kotlin DSL) with Version Catalogs (`libs.versions.toml`)

---

## Project Structure

```text
app/src/main/java/com/example/recipeapp/
├── data/
│   ├── remote/
│   │   ├── dto/                 # Data Transfer Objects (RecipeDto, RecipeResponse, AddRecipeRequest/Response)
│   │   ├── KtorClient.kt        # Ktor HTTP client configuration
│   │   └── RecipeAPIService.kt  # API endpoint definitions
│   └── repository/
│       └── RecipeRepositoryImpl.kt
├── domain/
│   └── repository/
│       └── RecipeRepository.kt  # Repository interface
├── presentation/
│   ├── components/              # Reusable UI components (MyTopBar, LoadingIndicator, ErrorMessage)
│   ├── navigation/              # RecipeNavHost & Routes
│   ├── screens/
│   │   ├── home/                # HomeScreen, HomeHeader, CategorySection, RecipeCard, SectionHeader
│   │   └── recipedetail/        # RecipeDetailScreen, RecipeDetailContent, DetailSection, InfoChip, StatItem
│   └── viewmodels/              # HomeViewModel & RecipeDetailViewModel
├── ui/theme/                    # Color, Theme, and Typography
└── MainActivity.kt
```

---

## Getting Started

### Prerequisites

- **Android Studio** (latest stable version recommended)
- **JDK 17+** (or the version configured in your Gradle Daemon JVM settings)
- An Android device or emulator

### Setup Instructions

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Bipulkumar009/Recipe-App.git
   ```
2. **Open in Android Studio:**
   Launch Android Studio, select **Open**, and choose the cloned project folder.
3. **Sync Gradle:**
   Let Android Studio download dependencies and generate the local `local.properties` file automatically.
4. **Run the App:**
   Select your emulator or physical device and click **Run** (Shift + F10).

---

## API Note

This project uses a free public dummy API for demonstration and learning purposes. No private API keys are required to build and run the app.

---

## License

This project is open source and available under the [MIT License](LICENSE).
