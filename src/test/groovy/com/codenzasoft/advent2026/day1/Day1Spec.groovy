package com.codenzasoft.advent2026.day1


import spock.lang.Specification

class Day1Spec extends Specification {

    def "test part 1 sample"() {
        setup:
        var lines = [
                "57",
                "57",
                "55",
                "57",
                "76",
                "78",
                "57",
                "45",
                "43",
                "78",
                "43",
                "76",
                "43",
                "78",
                "57",
                "45",
                "57",
                "76",
                "43",
                "43",
                "76",
        ]

        when:
        var part1 = Day1.part1(lines)
        var part2 = Day1.part2(lines)

        then:
        part1 == 186276
        part2 == 193050
    }

}
