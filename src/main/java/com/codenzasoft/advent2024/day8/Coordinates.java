package com.codenzasoft.advent2024.day8;

public record Coordinates(int x, int y) {

  public Coordinates subtract(final Coordinates other) {
    return new Coordinates(x - other.x(), y - other.y());
  }

  public Coordinates add(final Coordinates other) {
    return new Coordinates(x + other.x(), y + other.y());
  }

  public Coordinates getLowestCommonFactor() {
    int x = this.x();
    int y = this.y();
    while (x % 2 == 0) {
      x /= 2;
    }
    while (y % 2 == 0) {
      y /= 2;
    }
    return new Coordinates(x, y);
  }
}
