# 디자인 토큰

index.html의 디자인 시스템을 Android Compose 코드로 1:1 이식했습니다.

---

## 색상 (`presentation/theme/Color.kt`)

| 토큰 | Hex | 용도 |
|------|-----|------|
| `BgColor` | `#0B0B0F` | 앱 전체 배경 |
| `SurfaceColor` | `#15161A` | 서피스 |
| `CardColor` | `#1D1F24` | 카드 배경 |
| `CardHiColor` | `#23252B` | 하이라이트 카드 (그라데이션 상단) |
| `BorderColor` | `rgba(255,255,255, 6%)` | 기본 테두리 |
| `BorderHiColor` | `rgba(255,255,255, 12%)` | 강조 테두리 |
| `LimeColor` | `#A3FF3F` | 주 액센트 (버튼, 선택 상태, 마커) |
| `SkyColor` | `#5AC8FA` | 보조 액센트 |
| `OrangeColor` | `#FF9B5A` | 경고 (쉐도잉 점수 중간) |
| `RedColor` | `#FF5A5A` | 에러 (녹음 중, 오답) |
| `TextPrimary` | `#FFFFFF` | 기본 텍스트 |
| `TextSecondary` | `#A1A1AA` | 보조 텍스트 |
| `TextTertiary` | `#6E6E76` | 힌트, 라벨 |

### MaterialTheme 매핑

```kotlin
primary        = LimeColor
onPrimary      = BgColor
secondary      = SkyColor
background     = BgColor
surface        = SurfaceColor
surfaceVariant = CardColor
outline        = BorderColor
```

---

## 타이포그래피 (`presentation/theme/Type.kt`)

| 스타일 | 크기 | 굵기 | 자간 | 용도 |
|--------|------|------|------|------|
| `headlineLarge` | 32sp | Bold | -0.8sp | 웰컴 타이틀 |
| `headlineMedium` | 26sp | Bold | -0.6sp | 온보딩 스크린 H1 |
| `titleLarge` | 19sp | SemiBold | -0.3sp | AI 코치 카드 제목 |
| `titleMedium` | 15sp | SemiBold | -0.2sp | 카드 제목, 메뉴 항목 |
| `bodyLarge` | 15sp | Normal | -0.1sp | 채팅 버블 텍스트 |
| `bodyMedium` | 14sp | Normal | 0 | 일반 본문 |
| `bodySmall` | 12sp | Normal | 0 | 서브 텍스트 |
| `labelSmall` | 11sp | SemiBold | 1sp | 대문자 레이블 (PART 5 등) |

---

## 공유 컴포넌트 (`presentation/components/SharedComponents.kt`)

### AIOrb
```kotlin
AIOrb(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    active: Boolean = false   // true → 내부 닷이 펄싱 애니메이션
)
```
- 라임 테두리 원 + 중앙 라임 닷
- `active = true` 시 InfiniteTransition으로 scale 1.0 ↔ 1.15 반복

### CtaButton
```kotlin
CtaButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
)
```
- 활성: 라임 배경 + 검정 텍스트, 높이 56dp, radius 16dp
- 비활성: `rgba(255,255,255, 6%)` 배경 + Tertiary 텍스트

### OnboardingTopBar
```kotlin
OnboardingTopBar(
    step: Int,
    total: Int,
    onBack: (() -> Unit)? = null
)
```
- 뒤로 버튼 (null이면 빈 공간) + "step / total" 텍스트
- 하단에 `ProgressBar` 포함

### ProgressBar
```kotlin
ProgressBar(step: Int, total: Int)
```
- 높이 3dp, 라임 채움, `step/total` 비율

### ChoiceCard
```kotlin
ChoiceCard(
    icon: String,
    label: String,
    sub: String? = null,
    selected: Boolean,
    onClick: () -> Unit,
    multiSelect: Boolean = false   // true → 체크박스, false → 라디오
)
```
- 선택 시: 라임 테두리 + `rgba(LimeColor, 6%)` 배경
- `multiSelect`: 체크박스 스타일 (우측 상단 모서리), 단일 선택: 원형 라디오

### FeatureTopBar
```kotlin
FeatureTopBar(
    title: String,
    sub: String? = null,
    onBack: () -> Unit,
    trailing: @Composable (() -> Unit)? = null
)
```
- 뒤로 버튼 + 제목/서브타이틀 + 우측 슬롯 (배지, 단어 수 등)

---

## 반복 UI 패턴

### 카드 컨테이너
```kotlin
Modifier
    .background(CardColor, RoundedCornerShape(18.dp))
    .border(1.dp, BorderColor, RoundedCornerShape(18.dp))
    .padding(18.dp)
```

### 라임 강조 배경 (선택 상태)
```kotlin
background = Color(0x0FA3FF3F)  // LimeColor 6% 투명도
border     = LimeColor
```

### 대문자 섹션 레이블
```kotlin
Text(
    "QUICK START",
    fontSize = 11.sp,
    fontWeight = FontWeight.SemiBold,
    color = TextTertiary,
    letterSpacing = 1.sp
)
```

### 라임 그라데이션 바
```kotlin
Brush.horizontalGradient(listOf(Color(0x88A3FF3F), LimeColor))
```
