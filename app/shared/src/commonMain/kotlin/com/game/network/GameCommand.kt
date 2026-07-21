package com.game.network

import com.game.board.ZoneId
import kotlinx.serialization.Serializable

@Serializable
sealed class GameCommand {


    @Serializable
    data class JoinLobby(

        val playerId: String,

        val playerName: String

    ) : GameCommand()


    @Serializable
    data class LeaveLobby(

        val playerId: String

    ) : GameCommand()


    @Serializable
    data object StartGame : GameCommand()


    @Serializable
    data class MovePlayer(

        val playerId: String,

        val destination: ZoneId

    ) : GameCommand()

}