package com.game.server

import com.game.lobby.Lobby
import com.game.network.CommandHandler

class GameServer {


    private val lobby = Lobby()


    private val commandHandler =
        CommandHandler(
            lobby
        )


    fun getLobby(): Lobby {

        return lobby

    }


    fun getCommandHandler(): CommandHandler {

        return commandHandler

    }
}