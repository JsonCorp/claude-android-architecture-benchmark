# EnglishAI — 안드로이드 앱 구현 문서

`index.html` 디자인 목업을 기반으로 만든 AI 영어 학습 앱의 안드로이드 네이티브 구현 문서.

- **작성일**: 2026-05-16
- **대상**: Android 8.0 (API 26) 이상
- **언어/플랫폼**: Kotlin + Jetpack Compose

---

## 1. 아키텍처 개요

안드로이드 공식 권장 [3계층 아키텍처](https://developer.android.com/topic/architecture)를 따르며, 도메인 계층을 명시적으로 분리해 **클린 아키텍처**의 의존성 규칙을 지킨다.

```
┌─────────────────────────────────────────┐
│ UI Layer (Presentation)                 │
│ - Compose Screens                       │
│ - ViewModels (StateFlow)                │
│ - Navigation                            │
└──────────────┬──────────────────────────┘
               │ depends on
               ▼
┌─────────────────────────────────────────┐
│ Domain Layer                            │
│ - Models (pure Kotlin)                  │
│ - Repository Interfaces                 │
│ - UseCases                              │
└──────────────┬──────────────────────────┘
               │ depends on (interface only)
               ▼
┌─────────────────────────────────────────┐
│ Data Layer                              │
│ - Repository Impls                      │
│ - DataStore (local)                     │
│ - AiCoachApi (mock remote)              │
└─────────────────────────────────────────┘
```

**의존성 방향**: UI → Domain ← Data. Domain은 어떤 안드로이드/플랫폼 API도 모른다.

---

## 2. 모듈 / 패키지 구조

단일 모듈 `app/` 안에서 패키지로 계층을 분리.

```
com.englishai.app/
├── EnglishAIApplication.kt   ← Hilt 진입점
├── MainActivity.kt           ← 단일 액티비티 + RootViewModel
├── di/
│   ├── AppModule.kt
│   └── RepositoryModule.kt
├── domain/
│   ├── model/                ← 순수 Kotlin 데이터
│   ├── repository/           ← 인터페이스
│   └── usecase/              ← 비즈니스 로직 단위
├── data/
│   ├── local/                ← DataStore, StaticContentSource
│   ├── remote/               ← AiCoachApi (mock)
│   └── repository/           ← *Impl
└── ui/
    ├── theme/                ← Color, Type, Theme
    ├── components/           ← 재사용 컴포저블
    ├── navigation/           ← AppDestinations, AppNavGraph
    └── screens/
        ├── welcome/
        ├── onboarding/       ← name/goal/job/situations + 공용 VM
        ├── leveltest/        ← intro/Q/analyzing/result + 공용 VM
        ├── home/
        ├── chat/
        ├── shadowing/
        ├── diary/
        ├── phrases/
        └── toeic/
```

---

## 3. Domain 계층

### 3.1 모델 (`domain/model/`)

| 모델 | 역할 |
|------|------|
| `UserProfile` | 이름, 목표 ID, 직무 ID, 상황 ID 집합, 레벨 코드, 온보딩 완료 플래그 |
| `Goal`, `JobRole`, `Situation` | 정적 옵션 enum (`id`, `emoji`, `label`, `sub`) |
| `Level`, `LevelResult`, `LevelPlanRow` | A1~C2 레벨 + 평가 결과 + 학습 계획 행 |
| `TestQuestion`, `TestOption` | 레벨테스트 문항 (텍스트/오디오 공용) |
| `ChatMessage`, `Correction` | AI 채팅 메시지 + 자연스러운 표현 교정 |
| `Phrase` | 오늘의 표현 카드 |
| `ToeicQuestion`, `ToeicOption` | TOEIC 문항 |
| `ShadowingSentence`, `ShadowingScore` | 쉐도잉 대상 문장 + 점수 |
| `DiaryAnalysis`, `DiaryFix`, `DiaryTakeaway` | 일기 AI 분석 결과 |
| `HomeFeature` | 홈 화면 퀵스타트 카드용 enum |

### 3.2 Repository 인터페이스 (`domain/repository/`)

```kotlin
interface UserRepository {
    val profile: Flow<UserProfile>
    suspend fun saveName(name: String)
    suspend fun saveGoal(goalId: String)
    suspend fun saveJob(jobId: String)
    suspend fun saveSituations(situationIds: Set<String>)
    suspend fun saveLevel(levelCode: String)
    suspend fun markOnboardingCompleted()
    suspend fun reset()
}

interface LearningRepository {
    fun testQuestions(): List<TestQuestion>
    suspend fun evaluateLevel(answers: List<String?>, name: String): LevelResult
    fun phrases(): List<Phrase>
    fun shadowingSentence(index: Int): ShadowingSentence
    suspend fun scoreShadowing(sentenceIndex: Int): ShadowingScore
    fun toeicQuestions(): List<ToeicQuestion>
    suspend fun analyzeDiary(text: String): DiaryAnalysis
}

interface ChatRepository {
    val messages: Flow<List<ChatMessage>>
    suspend fun sendUserMessage(text: String)
    suspend fun loadInitialScript()
    suspend fun reset()
}
```

### 3.3 UseCase (`domain/usecase/`)

각 유스케이스는 `@Inject`로 Repository를 받아 단일 책임의 `operator fun invoke`를 제공.

- 온보딩: `SaveNameUseCase`, `SaveGoalUseCase`, `SaveJobUseCase`, `SaveSituationsUseCase`, `CompleteOnboardingUseCase`, `ResetOnboardingUseCase`, `ObserveUserProfileUseCase`
- 레벨테스트: `GetTestQuestionsUseCase`, `EvaluateLevelUseCase`(평가 후 레벨 저장까지 책임)
- 채팅: `ObserveChatUseCase`, `LoadInitialChatUseCase`, `SendChatMessageUseCase`
- 콘텐츠: `GetPhrasesUseCase`, `GetShadowingSentenceUseCase`, `ScoreShadowingUseCase`, `GetToeicQuestionsUseCase`, `AnalyzeDiaryUseCase`

---

## 4. Data 계층

### 4.1 로컬 (`data/local/`)

- **`UserPreferences`** — DataStore Preferences로 `UserProfile`을 `Flow`로 노출. 키는 `name / goal / job / situations / level / onboarded`.
- **`StaticContentSource`** — 레벨테스트 문항, 채팅 스크립트, 표현/쉐도잉/TOEIC 시드 데이터. 실제 서비스화 시 Room/원격 API로 대체.

### 4.2 원격 (`data/remote/`)

- **`AiCoachApi`** — LLM 호출을 시뮬레이션하는 mock. `delay(350ms)` 후 결과 반환.
  - `evaluateLevel(correctCount, name)` → 정답 수로 레벨 산출 + 맞춤 학습 계획
  - `scoreShadowing()` → 발음 5축 점수 + 피드백
  - `analyzeDiary(text)` → 문법 오류 / 자연스러운 표현 / 오늘의 배움
  - `replyTo(text)` → 사용자 메시지에 대한 코치 응답

### 4.3 Repository 구현 (`data/repository/`)

- `UserRepositoryImpl` — DataStore만 사용
- `LearningRepositoryImpl` — `StaticContentSource` + `AiCoachApi` 조합. `evaluateLevel`이 채점 계산을 처리하고 API에 넘김.
- `ChatRepositoryImpl` — 메모리 `MutableStateFlow<List<ChatMessage>>` 운영. 초기 3개 스크립트 후 사용자 입력에 따라 추가.

---

## 5. DI (Hilt)

```kotlin
@Module @InstallIn(SingletonComponent::class)
object AppModule { /* @ApplicationContext Context */ }

@Module @InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository
    @Binds @Singleton abstract fun bindLearningRepository(impl: LearningRepositoryImpl): LearningRepository
    @Binds @Singleton abstract fun bindChatRepository(impl: ChatRepositoryImpl): ChatRepository
}
```

- ViewModel은 `@HiltViewModel` + `@Inject constructor`
- Compose에서는 `hiltViewModel()`로 해결
- 레벨테스트 VM은 5개 화면 간 상태를 공유해야 하므로 `hiltViewModel(navController.getBackStackEntry(TEST_Q1))`로 백스택 엔트리에 스코프

---

## 6. UI 계층

### 6.1 테마

`AppColors` (다크 / 라임 강조), `Type` (Material3 `Typography` 매핑), `Theme` (`darkColorScheme` + 시스템 바 색 동기화).

| 토큰 | 값 |
|------|-----|
| Bg | `#0B0B0F` |
| Card | `#1D1F24` |
| Lime (강조) | `#A3FF3F` |
| TextPrimary / Secondary / Tertiary | `#FFFFFF / #A1A1AA / #6E6E76` |

### 6.2 공용 컴포넌트

- **`AIOrb`** — 라임 링 + 펄스 애니메이션, 사이즈 가변
- **`PrimaryCta` / `SecondaryCta`** — 56dp / 50dp 메인 버튼
- **`ChoiceCard`** — 단일/멀티 선택 + 이모지 + 보조 텍스트
- **`OnboardingTopBar`** — 뒤로가기 + step/total + 진행바
- **`FeatureTopBar`** — 기능 화면 상단 (제목 + 보조 + 우측 슬롯)
- **`Pill`** — 둥근 라벨

### 6.3 화면 ↔ ViewModel 매핑

| 화면 | ViewModel 또는 상태 소스 | 주요 동작 |
|------|------------------------|----------|
| WelcomeScreen | (없음, callback만) | 온보딩 시작 |
| NameScreen | OnboardingViewModel | 이름 저장 |
| GoalScreen | OnboardingViewModel | 목표 저장 |
| JobScreen | OnboardingViewModel | 직무 저장 |
| SituationsScreen | OnboardingViewModel | 상황 다중 저장 |
| TestIntroScreen | — | 테스트 시작 |
| TestQuestionScreen × 3 | LevelTestViewModel (Q1 백스택 엔트리 공유) | 답안 저장 |
| AnalyzingScreen | LevelTestViewModel | `LaunchedEffect`로 evaluate 호출, 4초 애니메이션 |
| ResultScreen | LevelTestViewModel | 레벨/플랜 표시 + 온보딩 완료 |
| HomeScreen | HomeViewModel | 프로필 표시 / 기능 진입 / 온보딩 리셋 |
| ChatScreen | ChatViewModel | 채팅 메시지 stream, 사용자 메시지 전송 |
| ShadowingScreen | ShadowingViewModel | 녹음 토글 → 점수 |
| DiaryScreen | DiaryViewModel | 텍스트 입력 + AI 분석 |
| PhrasesScreen | PhrasesViewModel | 카드 뒤집기 / 저장 / 다음 |
| ToeicScreen | ToeicViewModel | 10문제 풀이 + 결과 화면 |

### 6.4 화면 흐름 (Compose Navigation)

```
welcome
 └→ onboarding/name → onboarding/goal → onboarding/job → onboarding/situations
                                                                  ↓
                                                          test/intro
                                                          ↓
                                  test/q1 → test/q2 → test/q3 → test/analyzing
                                                                  ↓
                                                          test/result
                                                                  ↓
home  ─┬→ feature/chat
       ├→ feature/shadow
       ├→ feature/diary
       ├→ feature/phrases
       └→ feature/toeic
```

`MainActivity`는 `RootViewModel.profile.onboardingCompleted` 값으로 시작 destination을 `welcome` 또는 `home`으로 분기.

---

## 7. 데이터 흐름 예시 — 레벨테스트

1. 사용자가 `TestQuestionScreen`에서 답안 선택 → `LevelTestViewModel.setAnswer(i, id)`
2. 마지막 문항에서 "결과 확인" → `test/analyzing`으로 이동
3. `AnalyzingScreen`이 `LaunchedEffect`에서 `vm.evaluate()` 호출
4. `EvaluateLevelUseCase`가 `LearningRepository.evaluateLevel()` 호출 → `LearningRepositoryImpl`이 정답 수 계산 후 `AiCoachApi.evaluateLevel()` 호출 → `LevelResult` 반환
5. UseCase가 결과의 `level.code`를 `UserRepository.saveLevel()`로 영속화
6. `LevelTestViewModel._result.value = result` → `ResultScreen`이 collect로 받아 UI 표시

---

## 8. 빌드 / 실행

### 8.1 사용 라이브러리 버전

| 항목 | 버전 |
|------|------|
| Android Gradle Plugin | 8.7.3 |
| Kotlin | 2.0.21 |
| KSP | 2.0.21-1.0.27 |
| Compose BOM | 2024.12.01 |
| Compose Navigation | 2.8.5 |
| Hilt | 2.52 |
| Hilt Navigation Compose | 1.2.0 |
| DataStore Preferences | 1.1.1 |
| Coroutines | 1.9.0 |
| Java target | 17 |
| minSdk / targetSdk / compileSdk | 26 / 35 / 35 |

### 8.2 실행 방법

1. Android Studio (Ladybug 이상)에서 `D:\04.github\EnglishAI_Opus` 열기
2. "Sync Project with Gradle Files" 실행
   - gradle wrapper jar / `gradlew(.bat)` 스크립트가 없으면 IDE가 자동 생성
3. Run 'app' (에뮬레이터 또는 실기기)

CLI로 빌드하려면:
```bash
gradle wrapper      # 최초 1회, wrapper 스크립트 생성
./gradlew assembleDebug
```

---

## 9. 확장 포인트

| 항목 | 현재 구현 | 실제 서비스 전환 시 |
|------|----------|---------------------|
| 레벨 평가 | `AiCoachApi` mock | LLM API + 채점 백엔드 |
| 일기 분석 | 키워드 매칭 mock | 실제 NLP/LLM 호출 |
| 쉐도잉 점수 | 고정값 | 음성 인식 + 발음 평가 SDK |
| 채팅 응답 | 단순 echo | LLM 스트리밍 + 자연스러움 교정 |
| 콘텐츠 | `StaticContentSource` | Room 캐시 + 원격 fetch |
| 사용자 데이터 | DataStore | 인증/계정 + 동기화 |

도메인 계층은 모두 인터페이스로 추상화되어 있어 위 항목은 **Data 계층 구현체 교체만으로 가능**하다.

---

## 10. 파일 카운트

- 소스 / 리소스 파일 73개
  - Kotlin 53개 (Domain 16, Data 6, DI 2, UI 29)
  - 리소스 / 매니페스트 8개
  - Gradle 스크립트 4개
- 진입점: `EnglishAIApplication`, `MainActivity`

화면 17개를 모두 구현 (Welcome / Onboarding ×4 / LevelTest ×6 / Home / 기능 화면 ×5).
