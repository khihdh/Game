package com.game.server

import com.game.server.config.configureSerialization
import com.game.server.config.configureSockets
import io.ktor.server.engine.*
import io.ktor.server.netty.*

fun main() {

    embeddedServer(
        Netty,
        port = 8080,
        host = "0.0.0.0"
    ) {

        configureSockets()
        configureSerialization()

    }.start(wait = true)

}
//fun main() {
//    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
//        .start(wait = true)
//}
//
//fun Application.module() {
//    routing {
//        get("/") {
//            call.respondText(sayHello("Ktor"))
//        }
//    }
//}