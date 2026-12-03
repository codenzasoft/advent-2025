package com.codenzasoft.advent2026.day3;

import com.codenzasoft.advent2024.day6.Position;
import java.util.List;

public record Square(Position topLeft, Position topRight) {

  public List<Position> corners() {
    final int length = topRight().col() - topLeft().col();
    return List.of(topLeft(), topRight(), bottomRight(), bottomLeft());
  }

  public Position topVector() {
    return topRight().minus(topLeft());
  }

  public Position bottomRight() {
    return topRight().plus(topVector().rotate90Clockwise());
  }

  public Position bottomLeft() {
    return topLeft().plus(topVector().rotate90Clockwise());
  }
}
