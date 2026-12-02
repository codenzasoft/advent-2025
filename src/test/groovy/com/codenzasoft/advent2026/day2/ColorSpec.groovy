package com.codenzasoft.advent2026.day2

import com.codenzasoft.advent2024.day14.Grid
import spock.lang.Specification

class ColorSpec extends Specification {

    def "test distance between colors"() {
        when:
        var distance = from.distance(to)

        then:
        distance == expected

        where:
        from            | to            || expected
        Color.RED       | Color.RED     || 6
        Color.RED       | Color.ORANGE  || 1
        Color.RED       | Color.YELLOW  || 2
        Color.RED       | Color.GREEN   || 3
        Color.RED       | Color.BLUE    || 4
        Color.RED       | Color.VIOLET  || 5
        Color.ORANGE    | Color.RED     || 5
        Color.BLUE      | Color.YELLOW  || 4
        Color.VIOLET    | Color.RED     || 1
    }
}
