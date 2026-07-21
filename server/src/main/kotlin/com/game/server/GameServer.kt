package com.game.server

class GameServer {


    private val lobby =
        Lobby()


    fun getLobby(): Lobby {

        return lobby
    }

}