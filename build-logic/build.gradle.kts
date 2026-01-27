import org.gradle.kotlin.dsl.`kotlin-dsl`

plugins {
    `kotlin-dsl`
    `kotlin-dsl-precompiled-script-plugins`

}

repositories {
    mavenCentral()
    google()
}

dependencies {
//    compileOnly(libs.compose.gradlePlugin)
//    implementation(libs.compose.gradlePlugin)
//    implementation(libs.plugins.compose.compiler)
    implementation(libs.android.gradle.plugin)
    implementation(libs.kotlin.gradle.plugin)
    implementation(libs.kover.gradle.plugin)
    implementation(libs.detekt.gradle.plugin)
}