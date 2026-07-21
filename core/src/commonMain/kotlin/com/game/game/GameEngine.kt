package com.game.game

import com.game.board.ZoneId
import com.game.player.Player
import com.game.board.Board

class GameEngine {


    private val board = Board()


    private var state: GameState? = null



    fun createGame(
        players: List<Player>
    ) {

        state = GameState(
            board = board,
            players = players
        )
    }



    fun startGame() {

        requireState()
            .start()
    }



    fun getState(): GameState {

        return requireState()
    }



    fun movePlayer(
        playerId: String,
        destination: ZoneId
    ): Boolean {


        val currentState = requireState()


        val player = findPlayer(playerId)


        if (player != currentState.currentPlayer()) {
            return false
        }


        if (!board.isAdjacent(
                player.currentZone,
                destination
            )
        ) {
            return false
        }


        player.moveTo(destination)


        currentState.nextTurn()


        return true
    }



    private fun findPlayer(
        id: String
    ): Player {

        return requireState()
            .players
            .first {
                it.id == id
            }
    }



    private fun requireState(): GameState {

        return requireNotNull(state) {
            "Aucune partie n'a été créée"
        }
    }
}