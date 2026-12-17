package com.codenzasoft.advent2026.day12;

import com.codenzasoft.advent2024.day6.Direction;
import com.codenzasoft.advent2024.day6.Position;
import com.codenzasoft.advent2026.day10.Path;
import java.util.*;

public record MundaneRoom(int rows, int cols, Set<Position> walls, Map<Side, Position> doors) {

  public static MundaneRoom parse(List<String> input) {
    final int rows = input.size();
    final int cols = input.getFirst().length();
    Set<Position> walls = new HashSet<>();
    for (int i = 0; i < rows; i++) {
      String line = input.get(i);
      for (int j = 0; j < cols; j++) {
        final Position position = new Position(i, j);
        if (line.charAt(j) == '#') {
          walls.add(position);
        }
      }
    }
    final Map<Side, Position> doors = new HashMap<>();
    for (Side side : Side.values()) {
      doors.put(side, findDoor(side, rows, cols, walls));
    }
    return new MundaneRoom(rows, cols, walls, doors);
  }

  public boolean isWall(Position position) {
    return walls.contains(position);
  }

  public boolean isContained(Position position) {
    return position.row() >= 0
        && position.row() < rows
        && position.col() >= 0
        && position.col() < cols;
  }

  public Map<Crossing, Path> findCrossings() {
    final Map<Crossing, Path> crossings = new HashMap<>();
    final List<Crossing> list =
        List.of(
            new Crossing(Side.LEFT, Side.RIGHT),
            new Crossing(Side.LEFT, Side.TOP),
            new Crossing(Side.LEFT, Side.BOTTOM),
            new Crossing(Side.TOP, Side.BOTTOM),
            new Crossing(Side.TOP, Side.RIGHT),
            new Crossing(Side.BOTTOM, Side.RIGHT));
    final Map<Side, Position> doors = doors();
    for (Crossing crossing : list) {
      findShortestPath(doors.get(crossing.from()), doors.get(crossing.to()))
          .ifPresent(c -> crossings.put(crossing, c));
    }
    return crossings;
  }

  public Optional<Path> findShortestPath(Position start, Position end) {
    final List<Path> paths = new ArrayList<>();
    buildPaths(start, paths, Path.with(start), new HashSet<>(), end);
    if (paths.isEmpty()) {
      return Optional.empty();
    }
    paths.sort(Comparator.comparing(Path::length));
    return Optional.of(paths.getFirst());
  }

  private void buildPaths(
      final Position position,
      final List<Path> paths,
      final Path path,
      final Set<Position> visited,
      final Position end) {
    if (visited.contains(position)) {
      return;
    }
    visited.add(position);
    if (isWall(position)) {
      return;
    }
    if (end.equals(position)) {
      paths.add(path);
      return;
    }
    for (final Direction direction : Direction.values()) {
      final Position nextPosition = position.move(direction);
      if (isContained(nextPosition)) {
        buildPaths(nextPosition, paths, path.add(nextPosition), visited, end);
      }
    }
  }

  private static Position findDoor(Side side, int rows, int cols, Set<Position> walls) {
    switch (side) {
      case LEFT:
      case RIGHT:
        int col = (side == Side.LEFT) ? 0 : cols - 1;
        for (int row = 0; row < rows; row++) {
          final Position position = new Position(row, col);
          if (!walls.contains(position)) {
            return position;
          }
        }
      case TOP:
      case BOTTOM:
        int row = (side == Side.TOP) ? 0 : rows - 1;
        for (col = 0; col < cols; col++) {
          final Position position = new Position(row, col);
          if (!walls.contains(position)) {
            return position;
          }
        }
    }
    return null;
  }
}
