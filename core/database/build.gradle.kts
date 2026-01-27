plugins {
    id("com.onepercentbetter.android-library")
    id("com.google.devtools.ksp")
}

dependencies {
    ksp(libs.roomCompiler)
    implementation(libs.bundles.room)
    implementation(libs.bundles.kotlin)
    implementation(libs.bundles.koin)
    testImplementation(libs.bundles.test)
}
