package com.codenzasoft.advent2026.day5

import spock.lang.Specification

class Day5Spec extends Specification {

    def "test part 1"() {
        setup:
        var input = '[9] [*9] [/2] [1->9] [oct] [bksp]'

        when:
        var result = Day5.solvePart1(input)

        then:
        result == 4268
    }

    def "test part 2"() {
        setup:
        var input = '[9] [*9] [/2] [1->9] [oct] [bksp]'

        when:
        var result = Day5.solvePart2(input)

        then:
        result == 35332647
    }

}
