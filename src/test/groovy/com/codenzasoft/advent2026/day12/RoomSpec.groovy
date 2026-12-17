package com.codenzasoft.advent2026.day12

import spock.lang.Specification

class RoomSpec extends Specification {

    def "test parsing rooms"() {
        setup:
        var lines = [
                'Room "T":',
                '',
                '92tt9',
                '2929t',
                'TTt2T',
                'ttt29',
                '99t9t',
                '',
                '##.##',
                '##..#',
                '..#..',
                '#...#',
                '##.##',
                '',
                '',
                'Room "t":',
                '',
                't9tt9',
                '9t2tt',
                't9t9t',
                'tt22t',
                '9tt29',
                '',
                '##.##',
                '##..#',
                '..#..',
                '#..##',
                '##.##'
        ]

        when:
        var rooms = Room.parse(lines)

        then:
        rooms.size() == 2

        when:
        var r1 = rooms.getFirst()
        var r2 = rooms.getLast()

        then:
        r1.id() == 'T' as char
        r2.id() == 't' as char
    }
}
