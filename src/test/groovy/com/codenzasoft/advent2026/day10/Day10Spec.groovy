package com.codenzasoft.advent2026.day10

import com.codenzasoft.advent2024.day6.Position
import spock.lang.Specification

class Day10Spec extends Specification {

    def "test sample input"() {
        setup:
        var lines = [
                "###################",
                "#@#...#@....#@....#",
                "#.#.#.#.###.#.#####",
                "#...#.#.#.#.#.#...#",
                "#.#####.#.#.#.#.#.#",
                "#....S#...#S#...#S#",
                "###################",
                "",
                "#########################",
                "#@..#.#@....#@..#.#@....#",
                "#.###.#.#####.#.#.#####.#",
                "#.....#.#...#.#.#.#.#...#",
                "#####.#.#.###.###.#.#.###",
                "#....S#....S#....S#....S#",
                "#########################",
                "",
                "#########################",
                "#@..#...#@....#.#@......#",
                "#.#.#.#.#.#####.#.#.#####",
                "#.#...#.#.#.....#.#.....#",
                "#.#######.#.###.#.#####.#",
                "#...#...#.#...#.#.#...#.#",
                "#.#.#.###.###.#.#.###.#.#",
                "#.#....S#.....#S#...#..S#",
                "#########################"
        ]

        when:
        var regions = Region.parse(lines)

        then:
        regions.size() == 3

        when:
        var r1 = regions.getFirst()
        var shortestPath = r1.shortestPath(new Position(1,1))

        then:
        shortestPath == 8
        r1.sumShortestPaths() == 28
        Day10.solvePart1(lines) == 48384

        when:
        var paths = r1.buildShortestPaths(new Position(1,1))

        then:
        paths.size() == 1
        paths.getFirst().length() == 9
    }
}
