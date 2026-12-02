package com.codenzasoft.advent2026.day2

import spock.lang.Specification

class Day2Spec extends Specification {

    def "test traveling distances"() {
        when:
        var line = input
        var distance = Day2.solvePart1(line)

        then:
        distance == expected

        where:
        input                           || expected
        "obbvb"                         || 16
        "roygbv"                        || 11
        "vbgyor"                        || 30
        "vvvvvv"                        || 35
    }

    def "test maximize distance of string"() {
        setup:
        var input = "vrvbvg"

        when:
        var becomes = Day2.maximizeDistance(input)

        then:
        becomes == "rvvvbg"
    }

    def "test part 2"() {
        when:
        var line = input
        var distance = Day2.solvePart2(line)

        then:
        distance == expected

        where:
        input                           || expected
        "rybryb"                        || 32
        "vrvbvg"                        || 33
        "groovyyoyo"                    || 55
        "roygbvroygbvroygbv"            || 103
    }
}
