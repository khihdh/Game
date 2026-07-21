package com.game.server

import com.game.network.GameCommand
import io.ktor.websocket.*
import kotlinx.serialization.json.Json

class WebSocketHandler(
    private val gameServer: GameServer
) {


    suspend fun handle(
        session: DefaultWebSocketSession
    ) {


        for (frame in session.incoming) {


            if (frame is Frame.Text) {


                val text =
                    frame.readText()


                val command =
                    Json.decodeFromString<GameCommand>(
                        text
                    )


                gameServer
                    .getCommandHandler()
                    .handle(command)

            }
        }
    }
}