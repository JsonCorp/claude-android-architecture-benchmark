# 아키텍처

## 개요

Android 공식 가이드라인의 **3계층 아키텍처**와 **Clean Architecture** 원칙을 적용했습니다.  
의존성 주입은 **Hilt**를 사용합니다.

```
┌─────────────────────────────────────────────┐
│           Presentation Layer                │
│  (Compose UI / ViewModel / Navigation)      │
└──────────────────┬──────────────────────────┘
                   │ UseCase 호출
┌──────────────────▼──────────────────────────┐
│              Domain Layer                   │
│  (Model / Repository Interface / UseCase)   │
└──────────────────┬──────────────────────────┘
                   │ 인터페이스 구현
┌──────────────────▼──────────────────────────┐
│               Data Layer                    │
│  (DataStore / RepositoryImpl)               │
└─────────────────────────────────────────────┘
```

---

## 계층별 상세

### 1. Domain Layer (도메인 계층)

**위치:** `com.englishai.domain`

순수 Kotlin 코드만 포함하며, Android 프레임워크에 의존하지 않습니다.

#### Model
| 파일 | 내용 |
|------|------|
| `UserProfile.kt` | 사용자 프로필 데이터 클래스 + `GoalType`, `JobType`, `SituationType`, `EnglishLevel` enum |
| `TestQuestion.kt` | 레벨 테스트 문제 모델 + `LevelTestData` (샘플 3문제) |
| `ChatMessage.kt` | 채팅 메시지, 교정 카드 모델 + `PhrasesData`, `ToeicData` 샘플 |

#### Repository Interface
```kotlin
// domain/repository/UserPreferencesRepository.kt
interface UserPreferencesRepository {
    fun getUserProfile(): Flow<UserProfile>
    suspend fun saveName(name: String)
    suspend fun saveGoal(goal: GoalType)
    suspend fun saveJob(job: JobType)
    suspend fun saveSituations(situations: List<SituationType>)
    suspend fun saveLevel(level: EnglishLevel)
    suspend fun completeOnboarding()
    suspend fun resetOnboarding()
}
```

#### UseCase
각 UseCase는 단일 책임을 갖습니다. `operator fun invoke()`를 통해 함수처럼 호출합니다.

| UseCase | 역할 |
|---------|------|
| `GetUserProfileUseCase` | 사용자 프로필 Flow 반환 |
| `SaveNameUseCase` | 이름 저장 |
| `SaveGoalUseCase` | 목표 저장 |
| `SaveJobUseCase` | 직업 저장 |
| `SaveSituationsUseCase` | 상황 목록 저장 |
| `SaveLevelUseCase` | 영어 레벨 저장 |
| `CompleteOnboardingUseCase` | 온보딩 완료 플래그 저장 |
| `ResetOnboardingUseCase` | 전체 초기화 |

---

### 2. Data Layer (데이터 계층)

**위치:** `com.englishai.data`

#### UserPreferencesDataStore
`androidx.datastore:datastore-preferences`를 사용해 키-값 형태로 사용자 데이터를 영속화합니다.

```kotlin
// Preferences Key 목록
NAME                  → stringPreferencesKey
GOAL                  → stringPreferencesKey (GoalType.name)
JOB                   → stringPreferencesKey (JobType.name)
SITUATIONS            → stringSetPreferencesKey (Set<SituationType.name>)
LEVEL                 → stringPreferencesKey (EnglishLevel.name)
ONBOARDING_COMPLETE   → booleanPreferencesKey
STREAK_DAYS           → intPreferencesKey
```

#### UserPreferencesRepositoryImpl
`UserPreferencesRepository` 인터페이스를 구현합니다. DataStore를 주입받아 모든 저장/조회 로직을 위임합니다.

---

### 3. Presentation Layer (프레젠테이션 계층)

**위치:** `com.englishai.presentation`

#### 상태 관리 패턴
```
View (Compose Screen)
  ↕ collectAsState()
ViewModel (StateFlow<UiState>)
  ↕ invoke()
UseCase
  ↕
Repository
```

- **ViewModel** → `StateFlow`로 UI 상태를 노출
- **Screen** → `collectAsState()`로 상태를 구독
- 이벤트는 Screen → ViewModel 함수 호출

#### ViewModel 목록

| ViewModel | 담당 화면 | 주요 상태 |
|-----------|----------|----------|
| `OnboardingViewModel` | Welcome ~ Result (온보딩 전체) | `OnboardingState` (name, goal, job, situations, testAnswers) |
| `HomeViewModel` | HomeScreen | `UserProfile` (DataStore에서 수집) |
| `ChatViewModel` | ChatScreen | `ChatUiState` (visibleMessages, inputText) |

---

## DI (Hilt)

**위치:** `com.englishai.di`

```kotlin
// RepositoryModule.kt
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindUserPreferencesRepository(
        impl: UserPreferencesRepositoryImpl
    ): UserPreferencesRepository
}
```

- `@Binds` 방식: 인터페이스와 구현체를 바인딩 (인스턴스 생성 없음, 효율적)
- `@Singleton`: 앱 생명주기 동안 단일 인스턴스 유지
- `UserPreferencesDataStore`는 `@Singleton` + `@Inject constructor`로 자동 제공
- UseCase들은 `@Inject constructor`만으로 자동 제공 (별도 모듈 불필요)

### 의존성 그래프

```
SingletonComponent
    └── UserPreferencesDataStore (@Singleton, @Inject constructor)
    └── UserPreferencesRepositoryImpl (@Inject constructor)
            └── UserPreferencesRepository (interface) ← @Binds
    └── [각 UseCase] (@Inject constructor)

ViewModelComponent (per-ViewModel)
    └── OnboardingViewModel
            └── SaveNameUseCase, SaveGoalUseCase, ...
    └── HomeViewModel
            └── GetUserProfileUseCase, ResetOnboardingUseCase
    └── ChatViewModel (의존성 없음, 내부 데이터만 사용)
```

---

## 네비게이션

`androidx.navigation:navigation-compose`를 사용합니다.

- `Screen.kt`: sealed class로 모든 라우트를 타입 안전하게 정의
- `NavGraph.kt`: 단일 `NavHost`에 모든 화면 등록
- `OnboardingViewModel`을 NavGraph 수준에서 `hiltViewModel()`로 공유 → 온보딩 전체 화면에서 동일 ViewModel 인스턴스 사용

```kotlin
// 파라미터 전달이 필요한 라우트 예시
data object TestQuestion : Screen("test_question/{index}") {
    fun createRoute(index: Int) = "test_question/$index"
}
```

---

## 기술 스택 요약

| 영역 | 라이브러리 | 버전 |
|------|-----------|------|
| UI | Jetpack Compose BOM | 2024.06.00 |
| UI | Material3 | BOM 포함 |
| DI | Hilt | 2.51.1 |
| DI (코드 생성) | KSP | 1.9.24-1.0.20 |
| 상태관리 | ViewModel + StateFlow | lifecycle 2.8.2 |
| 로컬 저장 | DataStore Preferences | 1.1.1 |
| 네비게이션 | Navigation Compose | 2.7.7 |
| 비동기 | Kotlin Coroutines | 1.8.1 |
| 언어 | Kotlin | 1.9.24 |
| Compose 컴파일러 | kotlin-compiler-extension | 1.5.14 |
| AGP | Android Gradle Plugin | 8.4.2 |
| Gradle | Wrapper | 8.7 |
