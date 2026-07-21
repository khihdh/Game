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

    // Module partagé contenant le moteur du jeu
    api(project(":core"))
    implementation(project(":app:shared"))

    // Ktor
    implementation(libs.ktor.serverCore)
    implementation(libs.ktor.serverNetty)
    implementation(libs.ktor.serverWebsockets)
    implementation(libs.ktor.serverContentNegotiation)
    implementation(libs.ktor.serializationKotlinxJson)

    // Logs
    implementation(libs.logback)

    // Tests
    testImplementation(libs.ktor.serverTestHost)
    testImplementation(libs.kotlin.testJunit)
}