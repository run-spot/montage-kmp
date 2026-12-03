# Montage

Wanted Lab Design System for Compose Multiplatform

[English](GETTING_STARTED.en.md) | [한국어](GETTING_STARTED.kr.md)

![hero](https://static.wanted.co.kr/montage-github/thumbnail.png)

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://developer.android.com)
[![iOS](https://img.shields.io/badge/Platform-iOS-blue.svg)](https://developer.apple.com/ios/)
[![Desktop JVM](https://img.shields.io/badge/Platform-Desktop%20(JVM)-orange.svg)](https://kotlinlang.org/docs/multiplatform/multiplatform-dsl-reference.html)
[![Web Wasm](https://img.shields.io/badge/Platform-Web%20(Wasm)-purple.svg)](https://kotlinlang.org/docs/wasm-overview.html)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.21-blue.svg)](https://kotlinlang.org)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-Latest-brightgreen.svg)](https://developer.android.com/jetpack/compose)
[![Maven Central](https://img.shields.io/maven-central/v/run.thespot.montage/montage-kmp?label=Maven%20Central)](https://central.sonatype.com/artifact/run.thespot.montage/montage-kmp)



## Documentation

Visit [https://montage.wanted.co.kr](https://montage.wanted.co.kr) to view the documentation.


## 📦 Installation

Montage is distributed via **Maven Central**.
It supports Android, iOS, Desktop (JVM), and Web (Wasm).

### 1️⃣ Add Maven Central Repository

`settings.gradle.kts`

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}
```

### 2️⃣ Add Dependency

`build.gradle.kts`

```kotlin
dependencies {
    implementation("run.thespot.montage:montage-kmp:<latest-version>")
}
```

Current coordinates:

```text
groupId: run.thespot.montage
artifactId: montage-kmp
version: <latest-version>
```

## Getting Started

Please refer to the [GETTING_STARTED EN](GETTING_STARTED.en.md), [GETTING_STARTED KR](GETTING_STARTED.kr.md),  for installation and usage instructions.

## License

This project is licensed under the [MIT License](LICENSE).
