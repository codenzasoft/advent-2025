package com.codenzasoft.advent2026.day7

import spock.lang.Specification

class Day7Spec extends Specification {

    def "test sample data for part 1"() {
        setup:
        var lines = [
                "A is at 10606,13707",
                "B is +17,-161 from A",
                "C is -91,+60 from D",
                "E is at 10379,13888",
                "G is +0,-0 from H",
                "SHOVEL is between F and C",
                "F is at 9960,13817",
                "D is between E and B"
        ]

        when:
        var result = Day7.solvePart1(lines)

        then:
        result == new Coordinates("SHOVEL", 10185,13797)
    }
}
