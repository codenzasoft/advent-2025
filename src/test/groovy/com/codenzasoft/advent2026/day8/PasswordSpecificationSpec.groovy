package com.codenzasoft.advent2026.day8

import spock.lang.Specification

class PasswordSpecificationSpec extends Specification {

    def "test the sample input"() {
        setup:
        var lines = [
                "Seed: abcde",
                "Password start: 60",
                "Password length: 8"
        ]

        when:
        var spec = PasswordSpecification.parse(lines)

        then:
        spec.seed() == 'abcde'
        spec.start() == 60
        spec.length() == 8

        when:
        var pw = spec.generatePassword()

        then:
        pw == 'dceacbed'
    }
}
