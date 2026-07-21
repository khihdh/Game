package com.game.player

import com.game.board.ZoneId

class Player(

    val id: String,

    val name: String,

    zone: ZoneId = ZoneId.CENTER

) {

    var currentZone: ZoneId = zone
        private set


    internal fun moveTo(zone: ZoneId) {
        currentZone = zone
    }


    override fun toString(): String {
        return name
    }
}