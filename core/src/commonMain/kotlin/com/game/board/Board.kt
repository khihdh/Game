package com.game.board

import com.tonjeu.board.Zone

class Board {

    private val zones: Map<ZoneId, Zone> =
        ZoneId.entries.associateWith { id ->
            Zone(
                id = id,
                displayName = id.displayName
            )
        }


    private val connections: Map<ZoneId, Set<ZoneId>> =
        mapOf(

            ZoneId.CENTER to setOf(
                ZoneId.NORTH,
                ZoneId.NORTH_EAST,
                ZoneId.SOUTH_EAST,
                ZoneId.SOUTH,
                ZoneId.SOUTH_WEST,
                ZoneId.NORTH_WEST
            ),

            ZoneId.NORTH to setOf(
                ZoneId.CENTER,
                ZoneId.NORTH_EAST,
                ZoneId.NORTH_WEST
            ),

            ZoneId.NORTH_EAST to setOf(
                ZoneId.CENTER,
                ZoneId.NORTH,
                ZoneId.SOUTH_EAST
            ),

            ZoneId.SOUTH_EAST to setOf(
                ZoneId.CENTER,
                ZoneId.NORTH_EAST,
                ZoneId.SOUTH
            ),

            ZoneId.SOUTH to setOf(
                ZoneId.CENTER,
                ZoneId.SOUTH_EAST,
                ZoneId.SOUTH_WEST
            ),

            ZoneId.SOUTH_WEST to setOf(
                ZoneId.CENTER,
                ZoneId.SOUTH,
                ZoneId.NORTH_WEST
            ),

            ZoneId.NORTH_WEST to setOf(
                ZoneId.CENTER,
                ZoneId.SOUTH_WEST,
                ZoneId.NORTH
            )
        )


    fun zone(id: ZoneId): Zone =
        zones.getValue(id)


    fun zones(): Collection<Zone> =
        zones.values


    fun adjacentZones(id: ZoneId): Set<Zone> {

        return connections[id]
            ?.map { zone(it) }
            ?.toSet()
            ?: emptySet()
    }


    fun isAdjacent(
        first: ZoneId,
        second: ZoneId
    ): Boolean {

        return connections[first]
            ?.contains(second)
            ?: false
    }
}