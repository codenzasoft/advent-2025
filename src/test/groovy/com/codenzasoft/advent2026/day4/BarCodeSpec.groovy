package com.codenzasoft.advent2026.day4

import com.codenzasoft.advent2026.day2.Color
import spock.lang.Specification

import java.util.regex.Pattern

class BarCodeSpec extends Specification {

    def "test bar code colors"() {
        setup:
        var barcode = new BarCode(code)

        when:
        var colors = barcode.getColors()
        var set = new HashSet<>(expected)

        then:
        colors == set

        where:
        code            || expected
        'rgbrgbr'       || [Color.RED, Color.BLUE, Color.GREEN]
        '??b?'          || [Color.BLUE]
    }

    def "test wildcard count"() {
        when:
        var barcode = new BarCode(code)

        then:
        barcode.getWildcardCount() == expected

        where:
        code            || expected
        'rgbrgbr'       || 0
        '??b?'          || 3
    }

    def "test wildcard substitution"() {
        setup:
        var barcode = new BarCode('??b?')
        var sub = [Color.RED, Color.GREEN, Color.BLUE]

        when:
        var result = barcode.withWildcardSubstitution(sub)

        then:
        result == 'rgbb'
    }

    def "test regex matching"() {
        setup:
        var barcode = new BarCode('rgbrgbrgbr')
        var regex = barcode.getRegex()
        var pattern = Pattern.compile(regex)

        when:
        var matcher = pattern.matcher(barcode.code())
        var found = matcher.find()

        then:
        found
        matcher.group(1) == 'rgb'
        matcher.group(2) == 'r'
    }

    def "test min prefix search"() {
        setup:
        var barcode = new BarCode(code)

        when:
        var prefix = barcode.findMinPrefix()

        then:
        prefix == expected

        where:
        code            || expected
        'rgbrgbrgbr'    || 'rgb'
        '?rv'           || 'vr'
        '??b?????'      || 'b'
        'o??v???y'      || 'ovyvo'
        '??bg?v??'      || 'bvbg'
        '???'           || 'b'
    }
}
