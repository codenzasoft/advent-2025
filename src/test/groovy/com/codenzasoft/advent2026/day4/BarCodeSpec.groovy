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

    def "test min program search"() {
        setup:
        var barcode = new BarCode(code)

        when:
        var prefix = barcode.findMinBucket()

        then:
        prefix.length() == expected.length()

        where:
        code            || expected
        'rgbrgbrgbr'    || 'rgb'
        '?rv'           || 'vr'
        '??b?????'      || 'b'
        'o??v???y'      || 'ovyvo'
        '??bg?v??'      || 'bvbg'
        '???'           || 'b'
    }

    def "test suffix matching prefix"() {
        when:
        var suffix = BarCode.getSuffixMatchingFirstChars(code)

        then:
        suffix == expected

        where:
        code            || expected
        'rgbrgbrgbr'    || 'rgbr'
        'vrv'           || 'v'
        'rgbrg'         || 'rg'
    }

    def "test single line example"() {
        setup:
        var barCode = new BarCode('rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r')

        when:
        var result = barCode.findMinBucket()

        then:
        result.length() == 16
    }
}
