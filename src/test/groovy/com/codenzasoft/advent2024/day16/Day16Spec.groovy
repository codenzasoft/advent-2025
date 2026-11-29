package com.codenzasoft.advent2024.day16

import spock.lang.Specification

class Day16Spec extends Specification {

    def "test part 1"() {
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

        when:
        var result = new Day16().solvePart1(lines)

        then:
        result == 7036
    }
}
