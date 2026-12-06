package com.codenzasoft.advent2026.day6;

import com.codenzasoft.advent2024.day6.Position;
import java.util.HashMap;
import java.util.Map;

public class SquareGrid<T> {

  private final int size;
  private final Map<Position, T> grid = new HashMap<>();

  public SquareGrid(int size) {
    this.size = size;
  }

  public void add(Position position, T value) {
    grid.put(position, value);
  }

  public int size() {
    return size;
  }

  public T get(Position position) {
    return grid.get(position);
  }

  public String toString() {
    final StringBuilder builder = new StringBuilder();
    for (int row = 0; row < size; row++) {
      for (int col = 0; col < size; col++) {
        builder.append(get(new Position(row, col)));
        if (col < size - 1) {
          builder.append("-");
        }
      }
      builder.append("\n");
    }
    return builder.toString();
  }
}
