package com.codenzasoft.advent2026.day9;

import com.codenzasoft.advent2024.day6.Direction;
import com.codenzasoft.advent2024.day6.Position;
import java.util.*;

public record MainBoard(
    int rows, int columns, List<Position> obstacles, Map<Position, Trace> traces) {

  public static MainBoard parse(List<String> input) {
    final int rows = input.size();
    final int columns = input.getFirst().length();
    final List<Position> obstacles = new ArrayList<>();
    final Map<Position, Trace> traces = new HashMap<>();
    for (int i = 0; i < rows; i++) {
      final String line = input.get(i);
      for (int j = 0; j < columns; j++) {
        final Position position = new Position(i, j);
        final char c = line.charAt(j);
        switch (c) {
          case '#':
            obstacles.add(position);
            break;
          case '.':
            break;
          default:
            traces.put(position, Trace.fromChar(c));
            break;
        }
      }
    }
    return new MainBoard(
        rows,
        columns,
        Collections.unmodifiableList(obstacles),
        Collections.unmodifiableMap(traces));
  }

  public boolean isObstacle(final Position position) {
    return obstacles.contains(position);
  }

  public boolean isContained(final Position position) {
    return position.row() >= 0
        && position.row() < rows()
        && position.col() >= 0
        && position.col() < columns();
  }

  public boolean isEmpty(final Position position) {
    return !isObstacle(position) && getTrace(position).isEmpty() && isContained(position);
  }

  public Optional<Trace> getTrace(final Position position) {
    return Optional.ofNullable(traces.get(position));
  }

  public Set<Connection> getFixedConnections(final Position position) {
    if (!isEmpty(position)) {
      return Set.of();
    }
    final Set<Connection> connections = new HashSet<>();
    if (getTrace(position.move(Direction.UP))
        .map(t -> t.contains(Connection.BOTTOM))
        .orElse(false)) {
      connections.add(Connection.TOP);
    }
    if (getTrace(position.move(Direction.DOWN))
        .map(t -> t.contains(Connection.TOP))
        .orElse(false)) {
      connections.add(Connection.BOTTOM);
    }
    if (getTrace(position.move(Direction.LEFT))
        .map(t -> t.contains(Connection.RIGHT))
        .orElse(false)) {
      connections.add(Connection.LEFT);
    }
    if (getTrace(position.move(Direction.RIGHT))
        .map(t -> t.contains(Connection.LEFT))
        .orElse(false)) {
      connections.add(Connection.RIGHT);
    }
    return connections;
  }

  public Set<Connection> getOpenConnections(final Position position) {
    if (!isEmpty(position)) {
      return Set.of();
    }
    final Set<Connection> openConnections = new HashSet<>();
    for (final Direction direction : Direction.values()) {
      addConnectionIfOpen(position, direction, openConnections);
    }
    return openConnections;
  }

  private Connection getConnectionInDirection(final Direction direction) {
    return switch (direction) {
      case UP -> Connection.TOP;
      case DOWN -> Connection.BOTTOM;
      case LEFT -> Connection.LEFT;
      case RIGHT -> Connection.RIGHT;
    };
  }

  public void addConnectionIfOpen(
      final Position position, final Direction direction, final Set<Connection> connections) {
    if (isOpen(position, direction)) {
      connections.add(getConnectionInDirection(direction));
    }
  }

  public boolean isOpen(final Position position, final Direction direction) {
    final Position candidate = position.move(direction);
    if (isContained(candidate)) {
      if (!isObstacle(candidate)) {
        final Optional<Trace> trace = getTrace(candidate);
        return trace
            .map(
                value ->
                    value.getConnections().contains(getConnectionInDirection(direction).opposite()))
            .orElse(true);
      }
    }
    return false;
  }

  public MainBoard addTrace(final Trace trace, final Position position) {
    final Map<Position, Trace> nextTraces = new HashMap<>(traces);
    nextTraces.put(position, trace);
    return new MainBoard(rows(), columns(), obstacles, nextTraces);
  }

  public long getPositionFactor(final Position position) {
    return 1 + position.row() + (position.col() * 1000L);
  }

  public long getPrintTime(final Position position) {
    return getTrace(position).map(t -> t.getBaseTime() * getPositionFactor(position)).orElse(0L);
  }

  public long getTotalPrintTime() {
    long total = 0;
    for (int row = 0; row < rows(); row++) {
      for (int col = 0; col < columns(); col++) {
        total += getPrintTime(new Position(row, col));
      }
    }
    return total;
  }

  public String toString() {
    final StringBuilder builder = new StringBuilder();
    for (int row = 0; row < rows(); row++) {
      for (int col = 0; col < columns(); col++) {
        final Position position = new Position(row, col);
        if (isEmpty(position)) {
          builder.append(".");
        }
        if (isObstacle(position)) {
          builder.append("#");
        }
        final Optional<Trace> trace = getTrace(position);
        trace.ifPresent(value -> builder.append(value.getLabel()));
      }
      builder.append("\n");
    }
    return builder.toString();
  }
}
