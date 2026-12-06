package com.codenzasoft.advent2026.day6

import com.codenzasoft.advent2024.day6.Position
import spock.lang.Specification

class ConnectionSpec extends Specification {

    def "test building a square grid"() {
        setup:
        var lines = [
                "7-8",
                "6-9,8",
                "1-4,6",
                "5-7,6,2",
                "9-2,4",
                "3-1",
                "8-3"
        ]
        var connections = Connection.parse(lines)
        var graph = Connection.toGraph(connections)

        when:
        var grid = Connection.buildSquareGrid(graph)
        var r90 = grid.rotate90Clockwise()
        var r180 = r90.rotate90Clockwise()
        var r270 = r180.rotate90Clockwise()
        var flipV = r270.flipVertical()
        var flipH = r270.flipHorizontal()
        println(grid)
        println()
        println(r90)
        println()
        println(r180)
        println()
        println(r270)
        println()
        println(flipV)
        println()
        println(flipH)

        then:
        grid.size() == 3
        grid.get(new Position(1,1)) == 6
    }
}
