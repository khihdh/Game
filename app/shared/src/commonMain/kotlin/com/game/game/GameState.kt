package com.game.game

import com.game.board.Board
import com.game.player.Player

class GameState(

    val board: Board,

    val players: List<Player>

) {

    var currentPlayerIndex: Int = 0
        private set


    var status: GameStatus = GameStatus.WAITING
        private set


    fun currentPlayer(): Player {

        return players[currentPlayerIndex]
    }


    fun nextTurn() {

        currentPlayerIndex =
            (currentPlayerIndex + 1) % players.size
    }


    fun start() {

        require(players.size >= 2) {
            "Impossible de démarrer avec moins de 2 joueurs"
        }

        status = GameStatus.PLAYING
    }


    fun finish() {

        status = GameStatus.FINISHED
    }
}