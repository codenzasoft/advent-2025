package com.codenzasoft.advent2026.day10;

import com.codenzasoft.advent2024.day6.Position;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public record Path(List<Position> positions) implements Comparable<Path> {

  public static Path with(final Position position) {
    return new Path(List.of(position));
  }

  public Path add(Position position) {
    final List<Position> newPositions = new ArrayList<>(positions);
    newPositions.add(position);
    return new Path(Collections.unmodifiableList(newPositions));
  }

  public int length() {
    return positions.size();
  }

  @Override
  public int compareTo(Path o) {
    return Integer.compare(length(), o.length());
  }
}
