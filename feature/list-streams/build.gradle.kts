@file:Suppress("UnstableApiUsage")

plugins {
    id("com.onepercentbetter.android-library")
    id("com.onepercentbetter.compose")
    alias(libs.plugins.ksp)
}

dependencies {
    implementation(projects.core.networking)
    implementation(projects.core.navigation)
    implementation(projects.core.common)
    implementation(projects.core.ui)
    implementation(projects.core.database)

    implementation(libs.bundles.koin)
    implementation(libs.koin.annotations)
    ksp(libs.koin.compiler)

    implementation(libs.bundles.networking)
    implementation(libs.roomRuntime)
    implementation(libs.bundles.androidSupport)
    implementation(libs.coil)

    testImplementation(libs.bundles.test)
}

ksp {
    arg("KOIN_CONFIG_CHECK","true")
}