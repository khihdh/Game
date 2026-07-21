package com.game.lobby

import com.game.player.Player

object LobbyConverter {


    fun toPlayers(
        lobbyPlayers: List<LobbyPlayer>
    ): List<Player> {


        return lobbyPlayers.map {

            Player(
                id = it.id,
                name = it.name
            )

        }
    }
}