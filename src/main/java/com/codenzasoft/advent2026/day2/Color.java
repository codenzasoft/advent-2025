package com.codenzasoft.advent2026.day2;

public enum Color {
  RED,
  ORANGE,
  YELLOW,
  GREEN,
  BLUE,
  VIOLET;

  public static Color from(char c) {
    return switch (c) {
      case 'r' -> RED;
      case 'o' -> ORANGE;
      case 'y' -> YELLOW;
      case 'g' -> GREEN;
      case 'b' -> BLUE;
      case 'v' -> VIOLET;
      default -> null;
    };
  }

  public int distance(final Color color) {
    int from = this.ordinal();
    int to = color.ordinal();
    if (from == to) {
      return values().length;
    }
    if (from > to) {
      return to + values().length - from;
    } else {
      return to - from;
    }
  }
}
