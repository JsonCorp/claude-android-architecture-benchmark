# 빌드 환경 및 이슈 해결

## 빌드 환경

| 항목 | 버전 |
|------|------|
| OS | Windows 11 Pro 10.0.26200 |
| JDK | Java SE 17.0.12 (Oracle) |
| Android SDK | D:\Android\Sdk |
| Android Platform | android-34 |
| Gradle | 8.7 (wrapper) |
| AGP | 8.4.2 |
| Kotlin | 1.9.24 |
| Compose Compiler | 1.5.14 |

---

## 빌드 명령

```bash
# Debug APK 빌드
./gradlew assembleDebug

# Release APK 빌드
./gradlew assembleRelease

# 전체 클린 후 빌드
./gradlew clean assembleDebug
```

**출력 경로:** `app/build/outputs/apk/debug/app-debug.apk`

---

## Gradle Wrapper 생성 방법

프로젝트에 `gradlew.bat`이 없는 경우, 시스템에 Gradle이 미설치 상태라면  
Gradle 캐시(`~/.gradle/wrapper/dists/`)에서 직접 실행해 wrapper를 생성합니다.

```bash
# 캐시된 Gradle로 wrapper 생성
~/.gradle/wrapper/dists/gradle-8.7-bin/{hash}/gradle-8.7/bin/gradle wrapper --gradle-version 8.7
```

---

## local.properties 설정

Android SDK 경로가 환경 변수로 설정되지 않은 경우 프로젝트 루트에 생성합니다.

```properties
# local.properties
sdk.dir=D\:\\Android\\Sdk
```

> Windows 경로의 `\`는 `\\`로 이스케이프해야 합니다.

---

## 발생한 빌드 이슈 및 해결

### 이슈 1 — kotlin.plugin.compose 플러그인 미발견

**에러:**
```
Plugin [id: 'org.jetbrains.kotlin.plugin.compose', version: '1.9.24'] was not found
```

**원인:**  
`org.jetbrains.kotlin.plugin.compose` 플러그인은 **Kotlin 2.0.0 이상**에서만 제공됩니다.  
초기 설정에서 Kotlin 1.9.24를 사용하면서 이 플러그인을 참조했기 때문에 해결할 수 없었습니다.

**해결:**  
`libs.versions.toml`과 `app/build.gradle.kts`에서 `kotlin-compose` 플러그인을 제거하고,  
Kotlin 1.9.x 방식인 `composeOptions` 블록으로 대체했습니다.

```kotlin
// app/build.gradle.kts — 수정 후
android {
    ...
    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.kotlinCompilerExtension.get()
        // = "1.5.14"
    }
}
```

**Kotlin 버전별 Compose 컴파일러 버전 대응표 (참고):**

| Kotlin | Compose Compiler |
|--------|-----------------|
| 1.9.20 | 1.5.4 |
| 1.9.22 | 1.5.10 |
| 1.9.24 | 1.5.14 |
| 2.0.0+ | BOM 내장 (플러그인 방식) |

---

### 이슈 2 — Theme.Material.NoTitleBar 리소스 없음

**에러:**
```
ERROR: AAPT: error: resource android:style/Theme.Material.NoTitleBar not found.
```

**원인:**  
`android:Theme.Material.NoTitleBar`라는 스타일은 존재하지 않습니다.  
`NoTitleBar`는 `Theme.Material`의 variant가 아닙니다.

**해결:**  
올바른 스타일명으로 교체했습니다.

```xml
<!-- themes.xml — 수정 후 -->
<style name="Theme.EnglishAI" parent="android:Theme.Material.Light.NoActionBar">
    <item name="android:windowBackground">@android:color/black</item>
    <item name="android:statusBarColor">@android:color/transparent</item>
    <item name="android:navigationBarColor">@android:color/transparent</item>
    <item name="android:windowDrawsSystemBarBackgrounds">true</item>
</style>
```

---

### 이슈 3 — mipmap/ic_launcher 리소스 없음

**에러:**
```
ERROR: resource mipmap/ic_launcher (aka com.englishai:mipmap/ic_launcher) not found.
ERROR: resource mipmap/ic_launcher_round (aka com.englishai:mipmap/ic_launcher_round) not found.
```

**원인:**  
Launcher 아이콘 리소스 파일이 누락되었습니다.  
일반적으로 Android Studio 프로젝트 생성 시 자동으로 포함되지만, 수동 생성이라 없었습니다.

**해결:**  
`minSdk = 26`이므로 Adaptive Icon(API 26+)만으로 충분합니다. XML로 생성했습니다.

```
app/src/main/res/
├── drawable/
│   ├── ic_launcher_background.xml   (검정 배경 shape)
│   └── ic_launcher_foreground.xml   (라임색 벡터 아이콘)
└── mipmap-anydpi-v26/
    ├── ic_launcher.xml              (adaptive-icon)
    └── ic_launcher_round.xml        (adaptive-icon, 동일)
```

```xml
<!-- mipmap-anydpi-v26/ic_launcher.xml -->
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background"/>
    <foreground android:drawable="@drawable/ic_launcher_foreground"/>
</adaptive-icon>
```

---

## 최종 빌드 결과

```
BUILD SUCCESSFUL in 2m 23s
42 actionable tasks: 23 executed, 19 up-to-date
```

출력 파일: `app/build/outputs/apk/debug/app-debug.apk` **(17MB)**
