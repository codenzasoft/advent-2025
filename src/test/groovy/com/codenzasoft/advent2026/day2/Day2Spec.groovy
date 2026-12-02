package com.codenzasoft.advent2026.day2

import spock.lang.Specification

class Day2Spec extends Specification {

    def "test traveling distances"() {
        when:
        var lines = [ input ]
        var distance = Day2.solvePart1(lines)

        then:
        distance == expected

        where:
        input                           || expected
        "obbvb"                         || 16
        "roygbv"                        || 11
        "vbgyor"                        || 30
        "vvvvvv"                        || 35
    }
}
