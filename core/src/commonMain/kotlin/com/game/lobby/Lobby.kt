package com.game.lobby

class Lobby {


    companion object {

        const val MIN_PLAYERS = 2

        const val MAX_PLAYERS = 12
    }


    private val players =
        mutableListOf<LobbyPlayer>()


    private var status =
        LobbyStatus.WAITING


    fun join(player: LobbyPlayer): Boolean {
        if (players.size >= MAX_PLAYERS) {
            return false
        }

        if (players.any { it.id == player.id }) {
            return false
        }

        players.add(player)

        return true
    }

    fun leave(
        id: String
    ): Boolean {
        return true
    }


    fun canStart(): Boolean {
        return players.size >= MIN_PLAYERS
    }


    fun start(): Boolean {
        if (!canStart()) {
            return false
        }
        status = LobbyStatus.STARTING
        return true
    }


    fun state(): LobbyState {
        return LobbyState(
            players = players.toList(),
            status = status
        )
    }
}