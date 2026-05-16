# 파일 구조

## 전체 트리

```
EnglishAI/
│
├── docs/                                      ← 이 문서 폴더
│   ├── README.md
│   ├── architecture.md
│   ├── screens.md
│   ├── design-tokens.md
│   ├── build.md
│   └── file-structure.md
│
├── gradle/
│   └── libs.versions.toml                     ← 버전 카탈로그 (모든 의존성 버전 중앙 관리)
│
├── app/
│   ├── build.gradle.kts                       ← 앱 빌드 설정
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── res/
│       │   ├── values/
│       │   │   ├── strings.xml
│       │   │   └── themes.xml                 ← Theme.Material.Light.NoActionBar 상속
│       │   ├── drawable/
│       │   │   ├── ic_launcher_background.xml
│       │   │   └── ic_launcher_foreground.xml
│       │   └── mipmap-anydpi-v26/
│       │       ├── ic_launcher.xml
│       │       └── ic_launcher_round.xml
│       │
│       └── java/com/englishai/
│           │
│           ├── EnglishAIApp.kt                ← @HiltAndroidApp Application 클래스
│           │
│           ├── domain/                        ━━━━━━━━━━━━━━━━━━ 도메인 계층
│           │   ├── model/
│           │   │   ├── UserProfile.kt
│           │   │   ├── TestQuestion.kt
│           │   │   └── ChatMessage.kt
│           │   ├── repository/
│           │   │   └── UserPreferencesRepository.kt   (인터페이스)
│           │   └── usecase/
│           │       ├── GetUserProfileUseCase.kt
│           │       └── SaveOnboardingUseCase.kt        (7개 UseCase 포함)
│           │
│           ├── data/                          ━━━━━━━━━━━━━━━━━━ 데이터 계층
│           │   ├── local/
│           │   │   └── UserPreferencesDataStore.kt
│           │   └── repository/
│           │       └── UserPreferencesRepositoryImpl.kt
│           │
│           ├── di/                            ━━━━━━━━━━━━━━━━━━ DI (Hilt)
│           │   └── RepositoryModule.kt
│           │
│           └── presentation/                 ━━━━━━━━━━━━━━━━━━ UI 계층
│               │
│               ├── MainActivity.kt            ← @AndroidEntryPoint, enableEdgeToEdge
│               │
│               ├── theme/
│               │   ├── Color.kt
│               │   ├── Type.kt
│               │   └── Theme.kt
│               │
│               ├── navigation/
│               │   ├── Screen.kt              ← sealed class (모든 라우트 정의)
│               │   └── NavGraph.kt            ← NavHost, 온보딩 ViewModel 공유
│               │
│               ├── components/
│               │   └── SharedComponents.kt    ← AIOrb, CtaButton, ChoiceCard 등
│               │
│               ├── onboarding/
│               │   ├── OnboardingViewModel.kt ← 온보딩 전체 상태 관리
│               │   └── screens/
│               │       ├── WelcomeScreen.kt
│               │       ├── NameScreen.kt
│               │       ├── GoalScreen.kt
│               │       ├── JobScreen.kt
│               │       ├── SituationsScreen.kt
│               │       ├── TestIntroScreen.kt
│               │       ├── TestQuestionScreen.kt
│               │       ├── AnalyzingScreen.kt
│               │       └── ResultScreen.kt
│               │
│               ├── home/
│               │   ├── HomeViewModel.kt
│               │   └── HomeScreen.kt
│               │
│               └── features/
│                   ├── chat/
│                   │   ├── ChatViewModel.kt
│                   │   └── ChatScreen.kt
│                   ├── shadowing/
│                   │   └── ShadowingScreen.kt
│                   ├── diary/
│                   │   └── DiaryScreen.kt
│                   ├── phrases/
│                   │   └── PhrasesScreen.kt
│                   └── toeic/
│                       └── ToeicScreen.kt
│
├── build.gradle.kts                           ← 루트 빌드 (플러그인 선언만)
├── settings.gradle.kts                        ← 프로젝트 이름, include ":app"
├── gradle.properties
├── local.properties                           ← sdk.dir (git 미추적 파일)
└── index.html                                 ← 원본 디자인 프로토타입
```

---

## 파일별 역할 요약

### 도메인 계층

| 파일 | 역할 |
|------|------|
| `UserProfile.kt` | 앱의 핵심 도메인 모델. `GoalType`(5), `JobType`(6), `SituationType`(6), `EnglishLevel`(6) enum을 한 파일에 포함 |
| `TestQuestion.kt` | 레벨 테스트 문제 모델 + `LevelTestData` object (3문제 하드코딩 샘플) |
| `ChatMessage.kt` | 채팅/교정/표현/TOEIC 모델 통합. `PhrasesData`(5표현), `ToeicData`(3문제) 포함 |
| `UserPreferencesRepository.kt` | 데이터 저장/조회 인터페이스 (8개 메서드) |
| `GetUserProfileUseCase.kt` | Repository에서 Flow<UserProfile> 반환 |
| `SaveOnboardingUseCase.kt` | 온보딩 관련 UseCase 7개를 하나의 파일에 포함 |

### 데이터 계층

| 파일 | 역할 |
|------|------|
| `UserPreferencesDataStore.kt` | DataStore Preferences 래퍼. 7개 키로 사용자 데이터 영속화 |
| `UserPreferencesRepositoryImpl.kt` | Repository 인터페이스 구현체. DataStore 메서드 위임 |

### DI

| 파일 | 역할 |
|------|------|
| `RepositoryModule.kt` | `@Binds`로 인터페이스 ↔ 구현체 바인딩. `@SingletonComponent` |

### Presentation

| 파일 | 역할 |
|------|------|
| `MainActivity.kt` | `@AndroidEntryPoint`, `enableEdgeToEdge()`, `AppRoot()` 진입점. DataStore에서 온보딩 완료 여부를 읽어 시작 화면 분기 |
| `Screen.kt` | 모든 네비게이션 라우트를 sealed class로 타입 안전하게 정의 |
| `NavGraph.kt` | 전체 NavHost. OnboardingViewModel을 공유 ViewModel로 사용 |
| `SharedComponents.kt` | AIOrb, CtaButton, OnboardingTopBar, ProgressBar, ChoiceCard, FeatureTopBar |
| `OnboardingViewModel.kt` | 온보딩 8단계의 상태를 단일 StateFlow로 관리 |
| `HomeViewModel.kt` | DataStore에서 UserProfile 구독, 온보딩 리셋 |
| `ChatViewModel.kt` | 사전 정의된 CHAT_SCRIPT를 순차 노출하는 데모 로직 |

---

## 주요 설계 결정

### 1. OnboardingViewModel을 NavGraph 수준에서 공유
온보딩은 9개 화면(Welcome 제외)이 하나의 연속된 플로우이므로,  
각 화면에서 별도 ViewModel을 만드는 대신 NavGraph의 `NavBackStackEntry`에서  
`hiltViewModel()`을 한 번만 호출해 모든 온보딩 화면이 동일 인스턴스를 사용합니다.

### 2. UseCase 파일 통합
`SaveOnboardingUseCase.kt` 하나에 7개의 UseCase를 포함시켰습니다.  
각 UseCase가 1~2줄로 매우 단순해서 파일을 분리하면 오히려 파일 수만 늘어나기 때문입니다.

### 3. 샘플 데이터를 Domain 모델 파일에 포함
`LevelTestData`, `PhrasesData`, `ToeicData`는 현재 하드코딩된 샘플입니다.  
나중에 API로 대체할 때는 이 object들을 Repository + DataSource로 분리하면 됩니다.

### 4. ChatViewModel은 UseCase 없이 내부 데이터만 사용
채팅은 현재 고정 스크립트(CHAT_SCRIPT)를 순차 노출하는 데모입니다.  
실제 AI API 연동 시 ChatRepository와 UseCase를 추가하면 됩니다.
