plugins {
    id("com.onepercentbetter.android-library")
    alias(libs.plugins.ksp)
}

dependencies {
    ksp(libs.roomCompiler)
    implementation(libs.bundles.room)
    implementation(libs.bundles.kotlin)
    implementation(libs.bundles.koin)
    implementation(libs.koin.annotations)
    ksp(libs.koin.compiler)
    testImplementation(libs.bundles.test)
}

ksp {
    arg("KOIN_CONFIG_CHECK","true")
}
