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
        println(grid)

        then:
        grid.size() == 3
        grid.get(new Position(1,1)) == 6
    }
}
