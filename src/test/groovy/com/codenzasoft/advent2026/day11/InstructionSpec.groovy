package com.codenzasoft.advent2026.day11

import spock.lang.Specification

class InstructionSpec extends Specification {

    def "test an instruction"() {
        setup:
        var instruction = Instruction.parse("acc = acc + 48 if acc < 460")

        when:
        var acc = instruction.execute(new Accumulator(input))

        then:
        acc.value() == output

        where:
        input       || output
        10          || 58
        2026        || 2026
    }

    def "test sample input"() {
        setup:
        var lines = [
                "acc = acc + 48 if acc < 460",
                "acc = 1538 - acc",
                "acc = 2109 - acc if acc > 1055",
                "acc = acc + 513",
                "acc = acc + -8 if acc > 1554",
                "acc = 3937 - acc",
                "acc = 4773 - acc if acc > 2385",
                "acc = acc + 1 if acc > 2380",
                "acc = 4765 - acc if acc < 2382",
                "acc = acc + -1 if acc < 2384",
                "acc = 4769 - acc if acc < 2385",
                "acc = acc + -359"
        ]

        when:
        var result = Day11.solvePart1(lines)

        then:
        result == 3545
    }
}
