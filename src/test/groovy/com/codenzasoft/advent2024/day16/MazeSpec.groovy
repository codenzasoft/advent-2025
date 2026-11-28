package com.codenzasoft.advent2024.day16

import spock.lang.Specification

class MazeSpec extends Specification {

    def "test route searching"() {
        setup:
        var lines = [
                "###############",
                "#.......#....E#",
                "#.#.###.#.###.#",
                "#.....#.#...#.#",
                "#.###.#####.#.#",
                "#.#.#.......#.#",
                "#.#.#####.###.#",
                "#...........#.#",
                "###.#.#####.#.#",
                "#...#.....#.#.#",
                "#.#.#.###.#.#.#",
                "#.....#...#.#.#",
                "#.###.#.#.#.#.#",
                "#S..#.....#...#",
                "###############"
        ]
        var maze = Maze.parse(lines)
        var search = new RouteSearch(maze)

        when:
        var root = search.findRoutes()

        then:
        root != null
        root.hasExit()

        when:
        var routes = search.buildRoutes(root)

        then:
        routes.size() == 2
    }
}
