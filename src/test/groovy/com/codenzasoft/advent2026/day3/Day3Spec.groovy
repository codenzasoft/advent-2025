package com.codenzasoft.advent2026.day3

import spock.lang.Specification

class Day3Spec extends Specification {


    def "test simple sample for part 1"() {
        setup:
        var lines = [
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#"
        ]

        when:
        var num = Day3.solvePart1(lines)

        then:
        num == 1
    }

    def "test simple sample for part 2"() {
        setup:
        var lines = [
                ".#...",
                "....#",
                ".....",
                "#....",
                "...#."
        ]

        when:
        var num = Day3.solvePart2(lines)

        then:
        num == 1
    }

    def "test busy sample for part 1"() {
        setup:
        var lines = [
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#"
        ]

        when:
        var num = Day3.solvePart1(lines)

        then:
        num == 1
    }

    def "test busy sample for part 2"() {
        setup:
        var lines = [
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######"
        ]

        when:
        var num = Day3.solvePart2(lines)

        then:
        num == 196
    }
}
