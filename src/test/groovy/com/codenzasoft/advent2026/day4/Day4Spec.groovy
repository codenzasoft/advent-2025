package com.codenzasoft.advent2026.day4

import spock.lang.Specification

class Day4Spec extends  Specification {

    def "test the sample input"() {
        setup:
        var lines = [
                "rgbrgbrgbr",
                "?rv",
                "o??v???y",
                "??bg?v??",
                "??b?????",
                "???"
        ]

        when:
        var result = Day4.solvePart1(lines)

        then:
        result == 16
    }
}
