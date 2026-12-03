package com.codenzasoft.advent2026.day3;

import com.codenzasoft.advent2024.day6.Direction;
import com.codenzasoft.advent2024.day6.Position;
import java.util.List;

public record Square(Position topLeft, Position topRight) {

  public List<Position> corners() {
    final int length = topRight().col() - topLeft().col();
    return List.of(topLeft(), topRight(), bottomRight(), bottomLeft());
  }

  public int sideLength() {
    return topRight().col() - topLeft().col() + 1;
  }

  public Position bottomRight() {
    return topRight().move(Direction.DOWN, sideLength() - 1);
  }

  public Position bottomLeft() {
    return topLeft().move(Direction.DOWN, sideLength() - 1);
  }
}
