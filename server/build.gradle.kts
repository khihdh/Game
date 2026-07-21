plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.ktor)
}

group = "com.example.game"
version = "1.0.0"
application {
    mainClass = "com.example.game.ApplicationKt"
}

dependencies {
    api(project(":core"))
    implementation(libs.logback)
    implementation(libs.ktor.serverCore)
    implementation(libs.ktor.serverNetty)
    implementation(project(":app:shared"))
    implementation(project(":app:shared"))
    implementation(project(":app:shared"))
    implementation(project(":app:shared"))
    testImplementation(libs.ktor.serverTestHost)
    testImplementation(libs.kotlin.testJunit)
}