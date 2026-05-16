# AI English Coach — Android App

> index.html 디자인 프로토타입을 기반으로 제작한 Android 앱입니다.

## 문서 목차

| 파일 | 내용 |
|------|------|
| [architecture.md](./architecture.md) | 전체 아키텍처 설계 (3계층 + Clean Architecture + Hilt) |
| [screens.md](./screens.md) | 화면별 UI 명세 및 네비게이션 흐름 |
| [design-tokens.md](./design-tokens.md) | 디자인 토큰 (색상, 타이포그래피, 컴포넌트) |
| [build.md](./build.md) | 빌드 환경, 의존성, 빌드 이슈 해결 이력 |
| [file-structure.md](./file-structure.md) | 전체 파일 구조 및 각 파일 역할 |

## 프로젝트 개요

- **앱 이름:** AI English Coach
- **패키지:** `com.englishai`
- **minSdk:** 26 (Android 8.0 Oreo)
- **targetSdk:** 34 (Android 14)
- **빌드 결과:** `app/build/outputs/apk/debug/app-debug.apk` (17MB)

## 빠른 빌드

```bash
./gradlew assembleDebug
```

출력: `app/build/outputs/apk/debug/app-debug.apk`
