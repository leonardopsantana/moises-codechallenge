@file:Suppress("UnstableApiUsage")

plugins {
    id("com.onepercentbetter.application")
}

dependencies {
//    implementation(projects.featureFavorites)
//    implementation(projects.featureListStreams)
//    implementation(projects.featureProfile)
    implementation(projects.core.common)
    implementation(projects.core.ui)
    implementation(projects.core.navigation)
    implementation(projects.core.networking)
    implementation(projects.core.database)

    implementation(platform(libs.compose.bom))
    androidTestImplementation(platform(libs.compose.bom))

    implementation(libs.bundles.koin)
    implementation(libs.bundles.androidSupport)
    implementation(libs.bundles.compose)
    implementation(libs.bundles.kotlin)

    implementation(libs.lottie)
    implementation(libs.lottie)
    testImplementation(libs.bundles.test)

    // Kover - Combined report
    rootProject.subprojects.forEach { kover(it) }
}