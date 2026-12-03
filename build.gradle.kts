plugins {
    // The Wasm browser target applies Gradle's base plugin to the root project, which registers
    // `clean`. Apply it here first so the platform plugin does not hit a duplicate `clean` task.
    base
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.kotlin.plugin.compose) apply false
    alias(libs.plugins.compose.multiplatform) apply false
    alias(libs.plugins.maven.publish) apply false
}
