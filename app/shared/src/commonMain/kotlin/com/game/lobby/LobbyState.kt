package com.game.lobby

data class LobbyState(

    val players: List<LobbyPlayer>,

    val status: LobbyStatus
)