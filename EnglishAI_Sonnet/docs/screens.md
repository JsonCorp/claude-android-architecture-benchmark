# 화면 명세 및 네비게이션

## 네비게이션 흐름

```
WelcomeScreen
    │ "시작하기 →"
    ▼
NameScreen (Step 1/8)
    │ 이름 입력 후 "다음"
    ▼
GoalScreen (Step 2/8)
    │ 목표 선택 (단일)
    ▼
JobScreen (Step 3/8)
    │ 직업 선택 (단일)
    ▼
SituationsScreen (Step 4/8)
    │ 상황 선택 (복수)
    ▼
TestIntroScreen (Step 5/8)
    │ "레벨 테스트 시작"
    ▼
TestQuestionScreen × 3 (Step 6/8, index 0→1→2)
    │ 마지막 문제 → "결과 확인"
    ▼
AnalyzingScreen (Step 7/8)
    │ 자동 전환 (약 4초)
    ▼
ResultScreen (Step 8/8)
    │ "홈으로 →"  → popUpTo(Welcome, inclusive=true)
    ▼
HomeScreen
    ├── "회화 시작"    → ChatScreen
    ├── "쉐도잉"       → ShadowingScreen
    ├── "Daily TOEIC"  → ToeicScreen
    ├── "영어 일기"    → DiaryScreen
    └── "오늘 표현"    → PhrasesScreen
```

---

## 온보딩 화면

### WelcomeScreen
- AI Orb (라임 링 + 펄싱 애니메이션)
- 앱 슬로건: "매일 영어로 살아보세요"
- CTA: "시작하기 →" / "이미 계정이 있어요"
- 라우트: `welcome`

### NameScreen
- 입력 필드 (최대 20자, 글자 수 카운터)
- placeholder: "Jay"
- "다음" 버튼: 이름이 비어있으면 비활성화
- 라우트: `name`

### GoalScreen
- 단일 선택 라디오 카드 5개
  - 💼 업무에 영어가 필요해요
  - ✈️ 여행에서 자유롭고 싶어요
  - 🚀 커리어를 넓히고 싶어요
  - 🎓 시험 / 자격증 준비
  - 🎬 그냥 잘하고 싶어요
- 라우트: `goal`

### JobScreen
- 단일 선택 라디오 카드 6개
  - ⌨️ 개발자 / 엔지니어
  - 📊 기획 / PM / 마케팅
  - 🎨 디자인 / 크리에이티브
  - 🤝 영업 / 비즈니스
  - 📚 학생
  - ✦ 그 외
- 라우트: `job`

### SituationsScreen
- 복수 선택 체크박스 카드 6개
  - 🎙 회의 / 발표
  - ☕ 스몰토크 / 동료와 대화
  - ✉️ 이메일 / 메시지
  - 💬 면접 / 1:1 미팅
  - ✈️ 여행 / 일상 회화
  - 🎧 뉴스 / 팟캐스트 듣기
- CTA에 선택 개수 표시: "다음 (3개 선택)"
- 라우트: `situations`

### TestIntroScreen
- AI Orb (88dp)
- 테스트 구성 안내 카드:
  - 01 자연스러운 문장 고르기
  - 02 간단한 문법 빈칸
  - 03 듣기 — 한 문장
- 라우트: `test_intro`

### TestQuestionScreen
- 상단: "QUESTION 1 / 3" 레이블
- 문제 카드: 일반 텍스트 또는 오디오 플레이어
  - 빈칸 문제: `_____` → 라임색 밑줄로 표시
  - 오디오 문제: PlayArrow 버튼 + 파형 바
- 선택지: A/B/C(/D) 카드 — 선택 시 라임 테두리
- 마지막 문제 CTA: "결과 확인"
- 라우트: `test_question/{index}` (index: 0, 1, 2)

### AnalyzingScreen
- AI Orb (120dp, 펄싱)
- 단계 진행 리스트 (약 850ms 간격으로 순차 활성화):
  1. 답변 분석 중...
  2. 관심사 매칭 중...
  3. 맞춤 학습 계획 생성 중...
  4. 준비 완료!
- 완료 후 자동으로 ResultScreen으로 이동
- 라우트: `analyzing`

### ResultScreen
- 레벨 표시: **B1** / Intermediate
- 레벨 바: A1 ~ C2 스케일, B1 위치에 라임 닷 마커
- 개인화 피드백 텍스트
- AI 학습 계획 카드:
  - 하루 목표: 15분
  - 집중 영역: 업무 회화
  - 주제: 개발자 일상
- 라우트: `result`

---

## 홈 화면

### HomeScreen
- 라우트: `home`

**헤더**
- 인사말: "Good evening, {이름} 👋"
- 아바타 원형 버튼 (이름 첫 글자)

**스트릭 카드**
- 🔥 연속 일수 표시
- "오늘 15분만 채우면 streak 시작!"

**AI 코치 카드**
- AI Orb (32dp, active)
- 오늘의 추천 학습 주제
- "바로 시작 — 5분 →" 버튼 → ChatScreen

**Quick Start 그리드** (2열)
| 카드 | 이동 |
|------|------|
| 💬 회화 시작 | ChatScreen |
| 🎤 쉐도잉 | ShadowingScreen |
| 📝 Daily TOEIC | ToeicScreen |
| ✏️ 영어 일기 | DiaryScreen |
| ✨ 오늘 표현 | PhrasesScreen |

**하단 탭바** (비기능, UI만)
- ⌂ Home (활성, 라임 색)
- ◎ Learn
- ◐ Stats
- ○ Me

---

## 기능 화면

### ChatScreen (`chat`)
- 상단 바: "Daily Standup" + "LIVE" 라임 배지
- 채팅 버블:
  - AI 메시지: 왼쪽 정렬, 어두운 카드 배경
  - 사용자 메시지: 오른쪽 정렬, 라임 배경
- AI 메시지 아래 한국어 번역 텍스트
- 교정 카드 (▲ MORE NATURAL): 잘못된 문장 → 올바른 문장 + 설명
- 하단 입력창: 마이크 버튼 + 텍스트 입력 + 전송 버튼
- 전송 버튼은 CHAT_SCRIPT의 다음 메시지를 보여주는 데모 방식

### ShadowingScreen (`shadow`)
- 오늘의 문장 카드 (재생 속도 버튼 포함)
- 파형 시각화 (38개 바, 녹음 중 펄싱 애니메이션)
- 녹음 버튼: 탭으로 녹음/정지 토글 (라임 ↔ 레드)
- 점수 카드: 총점 87/100 + 4개 지표 (속도/억양/강세/자연스러움)
  - 지표별 색상: 85↑ 라임, 75↑ 스카이, 그 외 오렌지
- 하단: "다시 시도" / "다음 문장 →"

### DiaryScreen (`diary`)
- 상단: 날짜 + 단어 수 카운터
- 텍스트 편집 영역 (BasicTextField)
- AI 분석 섹션:
  - GRAMMAR: 잘못된 표현 → 올바른 표현 (취소선 → 라임)
  - NATIVE EXPRESSION: 더 자연스러운 대안 표현
  - 오늘의 배움 카드 (라임 배경)
- 하단: "저장하기" / "AI에게 분석 요청" CTA

### PhrasesScreen (`phrases`)
- 상단 진행 바 (5단계)
- 메인 플래시카드:
  - 태그 칩
  - 영어 문장 (큰 폰트)
  - 탭으로 한국어 뜻 토글
  - 듣기 버튼 + 북마크 버튼
- 예문 카드
- 하단: "모르겠어요" / "외웠어요 →" (다음 카드로)

### ToeicScreen (`toeic`)
- 상단 진행 바 (3문제)
- 문제 카드 (빈칸 강조 표시)
- 선택지 A/B/C/D
- "정답 확인" 버튼 클릭 후:
  - 정답: 라임 테두리
  - 오답: 레드 테두리
  - 해설 카드 표시
- "다음 문제 →" / 마지막은 "완료"
