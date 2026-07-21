package com.game.lobby

data class LobbyPlayer(

    val id: String,

    val name: String,

    var ready: Boolean = false
)