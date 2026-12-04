package com.codenzasoft.advent2026.day4;

import com.codenzasoft.advent2026.day2.Color;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.paukov.combinatorics3.Generator;

public record BarCode(String code) {

  public List<String> buckets(int size) {
    final List<String> buckets = new ArrayList<>();
    int index = 0;
    while (index < code().length()) {
      if (index + size > code().length()) {
        buckets.add(code().substring(index));
      } else {
        buckets.add(code().substring(index, index + size));
      }
      index += size;
    }
    return buckets;
  }

  public String findMinBucket() {
    for (int size = 1; size <= code().length(); size++) {
      final List<String> buckets = buckets(size);
      if (buckets.size() == 1) {
        return buckets.getFirst();
      }
      final String firstBucket = buckets.getFirst();
      for (int index = 0; index < firstBucket.length(); index++) {
        final int finalIndex = index;
        final List<String> toCompare =
            buckets.stream().filter(b -> b.length() > finalIndex).toList();
        long colors =
            toCompare.stream()
                .map(b -> b.charAt(finalIndex))
                .filter(c -> c != '?')
                .distinct()
                .count();
        if (colors == 1) {
          return firstBucket;
        }
      }
    }
    return code();
  }

  public boolean matches(final String seq1, final String seq2) {
    if (seq1.length() != seq2.length()) {
      return false;
    }
    for (int i = 0; i < seq1.length(); i++) {
      final char c1 = seq1.charAt(i);
      final char c2 = seq2.charAt(i);
      if (c1 != c2) {
        if (c1 != '?' && c2 != '?') {
          return false;
        }
      }
    }
    return true;
  }

  public Set<Color> getColors() {
    final Set<Color> colors = new HashSet<>();
    for (char c : code.toCharArray()) {
      final Color color = Color.from(c);
      if (color != null) {
        colors.add(color);
      }
    }
    return colors;
  }

  public int getWildcardCount() {
    int count = 0;
    for (char c : code.toCharArray()) {
      if (c == '?') {
        count++;
      }
    }
    return count;
  }

  public String withWildcardSubstitution(final List<Color> colors) {
    String result = code;
    for (Color color : colors) {
      result = result.replaceFirst("\\?", String.valueOf(color.character()));
    }
    return result;
  }

  public String findMinPrefix() {
    final List<Color> colors = new ArrayList<>(getColors());
    // special case single color or no colors
    if (colors.size() == 1) {
      return String.valueOf(colors.stream().findFirst().get().character());
    } else if (colors.isEmpty()) {
      return String.valueOf(Color.BLUE.character());
    }

    final Pattern pattern = Pattern.compile(getRegex());
    final int wildcardCount = getWildcardCount();
    String minPrefix = code();

    // Iterate over color combinations of size N (wildcard count)
    final Iterator<List<Color>> combinations =
        Generator.permutation(colors).withRepetitions(wildcardCount).iterator();

    while (combinations.hasNext()) {
      final List<Color> substitution = combinations.next();
      final String barcode = withWildcardSubstitution(substitution);
      final String suffix = getSuffixMatchingFirstChars(barcode);
      String analyze;
      if (suffix == null) {
        analyze = barcode;
      } else {
        analyze = barcode.substring(0, barcode.length() - suffix.length());
      }

      final Matcher matcher = pattern.matcher(analyze);
      if (matcher.find()) {
        final String prefix = matcher.group(1);
        //        final String suffix = matcher.group(2);
        //        if (prefix.length() > suffix.length() && prefix.length() < minPrefix.length()) {
        if (prefix.length() < minPrefix.length() && prefix.length() >= colors.size()) {
          minPrefix = prefix;
        }
      }
    }
    return minPrefix;
  }

  public String getRegex() {
    final StringBuilder colorGroup = new StringBuilder();
    colorGroup.append('[');
    for (Color color : getColors()) {
      colorGroup.append(color.character());
    }
    colorGroup.append(']');

    final StringBuilder regex = new StringBuilder();
    return regex.append("^(").append(colorGroup).append("+?)\\1*$").toString();
  }

  public static String getSuffixMatchingFirstChars(final String code) {
    List<String> matching = new ArrayList<>();
    for (int index = 0; index < code.length() / 2; index++) {
      final String suffix = code.substring(0, index + 1);
      if (code.endsWith(suffix)) {
        matching.add(suffix);
      }
    }
    ;
    if (matching.isEmpty()) {
      return null;
    }
    return matching.getLast();
  }
}
