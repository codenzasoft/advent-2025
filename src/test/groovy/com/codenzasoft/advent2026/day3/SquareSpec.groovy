package com.codenzasoft.advent2026.day3

import com.codenzasoft.advent2024.day6.Position
import spock.lang.Specification

class SquareSpec extends Specification {

    def "test square corners"() {
        setup:
        var tl = new Position(3,3)
        var tr = new Position(3,5)

        when:
        def sq = new Square(tl, tr)

        then:
        sq.bottomLeft() == new Position(5, 3)
        sq.bottomRight() == new Position(5, 5)
    }
}
