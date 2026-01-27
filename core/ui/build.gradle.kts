@file:Suppress("UnstableApiUsage")
plugins {
    id("com.onepercentbetter.android-library")
    id("com.onepercentbetter.compose")
}

android {
    namespace = "com.onepercentbetter.core.ui"
}

dependencies {
    implementation(projects.core.common)
    implementation(libs.bundles.koin)
    implementation(libs.bundles.kotlin)
    implementation(libs.bundles.androidSupport)
    testImplementation(libs.bundles.test)
    implementation(libs.coil)
}