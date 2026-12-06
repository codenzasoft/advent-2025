package com.codenzasoft.advent2026.day6

import spock.lang.Specification

class Day6Spec extends Specification {

    def "test sample input for day 6"() {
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

        when:
        var result = Day6.solvePart1(lines)

        then:
        result == 6
    }

}
