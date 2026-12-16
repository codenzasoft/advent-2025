package com.codenzasoft.advent2026.day12

import com.codenzasoft.advent2024.day6.Position
import spock.lang.Specification

class MundaneRoomSpec extends Specification {

    def "test room building"() {
        setup:
        var lines = [
                "##.##",
                "##..#",
                "..#..",
                "#...#",
                "##.##"
        ]

        when:
        var room = MundaneRoom.parse('T' as char, lines)
        var doors = room.getDoors()

        then:
        doors[Side.LEFT] == new Position(2,0)
        doors[Side.RIGHT] == new Position(2, 4)
        doors[Side.TOP] == new Position(0, 2)
        doors[Side.BOTTOM] == new Position(4, 2)

        when:
        var path = room.findShortestPath(doors[Side.LEFT], doors[Side.RIGHT])

        then:
        path.isPresent()
        path.get().length() == 7

        when:
        path = room.findShortestPath(doors[Side.LEFT], doors[Side.TOP])

        then:
        path.isPresent()
        path.get().length() == 9

        when:
        path = room.findShortestPath(doors[Side.LEFT], doors[Side.BOTTOM])

        then:
        path.isPresent()
        path.get().length() == 5

        when:
        var crossings = room.findCrossings()

        then:
        crossings.size() == 5
    }

    def "test room without crossings"() {
        setup:
        var lines = [
                "##.##",
                "###.#",
                "..#..",
                "#.###",
                "##.##"
        ]

        when:
        var room = MundaneRoom.parse('9' as char, lines)

        then:
        room.findCrossings().isEmpty()
    }
}
