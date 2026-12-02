package com.codenzasoft.advent2024.day16

import spock.lang.Specification

class MazeSpec extends Specification {

    def "test priority queue searching"() {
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
        var min = search.prioritySearch()

        then:
        min == 7036
    }

}
