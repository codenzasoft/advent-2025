package com.codenzasoft.advent2026.day5

import spock.lang.Specification

class ButtonSpec extends Specification {

    def "parse append button"() {
        when:
        var maybe = new AppendButton(0).from("[6]")

        then:
        maybe.isPresent()
        maybe.get().digit() == 6
    }

    def "parse divide button"() {
        when:
        var maybe = new DivideButton(0).from("[/6]")

        then:
        maybe.isPresent()
        maybe.get().divisor() == 6
    }

    def "parse divide button"() {
        when:
        var maybe = new MultiplyButton(0).from("[*6]")

        then:
        maybe.isPresent()
        maybe.get().factor() == 6
    }

    def "parse replace button"() {
        when:
        var maybe = new ReplaceButton(0,0).from("[6->7]")

        then:
        maybe.isPresent()
        maybe.get().original() == 6
        maybe.get().replacement() == 7
    }
}
