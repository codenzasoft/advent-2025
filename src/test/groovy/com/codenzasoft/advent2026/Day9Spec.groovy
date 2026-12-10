package com.codenzasoft.advent2026

import com.codenzasoft.advent2024.day6.Position
import com.codenzasoft.advent2026.day9.BoardAnalyzer
import com.codenzasoft.advent2026.day9.MainBoard
import spock.lang.Specification

class Day9Spec extends Specification {

    def "test small sample"() {
        setup:
        def lines = [
                "...#..",
                "......",
                "F...F.",
                "L..7..",
                "......",
                "...#.."
        ]
        def board = MainBoard.parse(lines)

        when:
        def result = BoardAnalyzer.analyze(board)
        println(result)
        def millis = result.getTotalPrintTime()

        then:
        board.getPositionFactor(new Position(0,0)) == 1
        board.getPositionFactor(new Position(25, 2)) == 2026
        millis == 290521
    }
}
