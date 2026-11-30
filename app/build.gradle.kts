plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.bibliaviva.app"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.bibliaviva.app"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    sourceSets.getByName("main").assets.srcDirs(
        rootProject.file("textos"),
        rootProject.file("tempos"),
        rootProject.file("plano")
    )
}
dependencies {
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.media3:media3-exoplayer:1.11.1")
    implementation("androidx.media3:media3-session:1.11.1")
}
