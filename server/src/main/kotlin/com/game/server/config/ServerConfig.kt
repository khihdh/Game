package com.game.server.config

import io.ktor.server.application.*
import io.ktor.server.websocket.*
import kotlin.time.Duration.Companion.seconds


fun Application.configureSockets() {

    install(WebSockets) {

        pingPeriod = 15.seconds

        timeout = 30.seconds

    }

}