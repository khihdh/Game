package com.game.network

import com.game.lobby.Lobby
import com.game.lobby.LobbyPlayer


class CommandHandler(
    private val lobby: Lobby
) {


    fun handle(
        command: GameCommand
    ) {
        when (command) {
            is GameCommand.JoinLobby -> {
                lobby.join(

                    LobbyPlayer(
                        id = command.playerId,
                        name = command.playerName
                    )
                )
            }

            is GameCommand.LeaveLobby -> {
                lobby.leave(
                    command.playerId
                )
            }

            GameCommand.StartGame -> {
                lobby.start()
            }

            is GameCommand.MovePlayer -> {
                println(
                    "Déplacement demandé : ${command.destination}"
                )
            }
        }
    }
}