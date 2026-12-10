package com.codenzasoft.advent2026.day9;

public enum Connection {
  TOP,
  BOTTOM,
  LEFT,
  RIGHT;

  public Connection opposite() {
    return switch (this) {
      case TOP -> BOTTOM;
      case BOTTOM -> TOP;
      case LEFT -> RIGHT;
      case RIGHT -> LEFT;
    };
  }
}
