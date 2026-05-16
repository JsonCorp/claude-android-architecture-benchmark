# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Purpose

This repository is an architecture benchmark comparing two Claude-generated Android apps side-by-side. Both `EnglishAI_Sonnet/` and `EnglishAI_Opus/` implement the same English-learning app from the same `index.html` design spec, using Android's official 3-layer clean architecture with Hilt DI.

## Build Commands

Each subdirectory is an independent Android Gradle project. Run commands from within the project directory (e.g., `EnglishAI_Sonnet/` or `EnglishAI_Opus/`):

```bash
# Assemble debug APK
./gradlew assembleDebug

# Run unit tests
./gradlew test

# Run a single test class
./gradlew test --tests "com.englishai.SomeTest"

# Install on connected device
./gradlew installDebug
```

On Windows use `gradlew.bat` instead of `./gradlew`.

## Architecture

Both projects use the same stack: Kotlin, Jetpack Compose, Hilt, Navigation Compose, DataStore Preferences, Coroutines/Flow, Material3. Target SDK 34, min SDK 26, Java 17, KSP for annotation processing.

### EnglishAI_Sonnet — `com.englishai`

```
data/
  local/UserPreferencesDataStore.kt   ← DataStore wrapper, exposes Flow<UserProfile>
  repository/UserPreferencesRepositoryImpl.kt
di/RepositoryModule.kt                ← single @Binds module
domain/
  model/                              ← UserProfile, TestQuestion, ChatMessage (sealed enums inline)
  repository/UserPreferencesRepository.kt
  usecase/                            ← GetUserProfileUseCase, SaveOnboardingUseCase
presentation/
  components/SharedComponents.kt
  features/{chat,diary,phrases,shadowing,toeic}/
  home/HomeScreen.kt + HomeViewModel.kt
  navigation/NavGraph.kt              ← single flat composable, one shared OnboardingViewModel
  onboarding/OnboardingViewModel.kt + screens/
  theme/
```

Navigation is a flat `NavHost` in `NavGraph.kt`. One `OnboardingViewModel` (scoped to the nav graph) holds all onboarding state including level-test answers.

### EnglishAI_Opus — `com.englishai.app`

```
data/
  local/UserPreferences.kt + StaticContentSource.kt
  remote/AiCoachApi.kt                ← mock AI backend with simulated delay
  repository/{User,Learning,Chat}RepositoryImpl.kt
di/{App,Repository}Module.kt
domain/
  model/                              ← richer: Goal, JobRole, Situation, Level as separate enums
  repository/{User,Learning,Chat}Repository.kt  ← three distinct interfaces
  usecase/                            ← grouped: OnboardingUseCases, LevelTestUseCases, ChatUseCases, ContentUseCases
ui/
  components/{AIOrb,PrimaryCta,ChoiceCard,FeatureTopBar,Pill,OnboardingTopBar}.kt
  navigation/AppNavGraph.kt           ← split into NavGraphBuilder extensions per flow
  screens/{welcome,onboarding,leveltest,home,chat,shadowing,diary,phrases,toeic}/
  theme/
```

Navigation is split into `welcomeFlow`, `onboardingFlow`, `levelTestFlow`, `homeFlow` extension functions on `NavGraphBuilder`. Level test has its own `LevelTestViewModel` shared across question screens via `hiltViewModel(navController.getBackStackEntry(TEST_Q1))`.

## Key Differences to Note

| Concern | Sonnet | Opus |
|---|---|---|
| UI package | `presentation/` | `ui/` |
| Nav graph | Flat single function | Split into flow extensions |
| Onboarding VM | One VM for all onboarding + test | Separate `OnboardingViewModel` and `LevelTestViewModel` |
| Repositories | Single `UserPreferencesRepository` | Three repos: User, Learning, Chat |
| Domain models | Enums embedded in model files | Separate enum files per concept |
| Remote layer | None (mock in VM) | `AiCoachApi` mock with `delay()` |
