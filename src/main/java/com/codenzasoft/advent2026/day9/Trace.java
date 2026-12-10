package com.codenzasoft.advent2026.day9;

import java.util.Set;

public enum Trace {
  VERTICAL('|', 2),
  HORIZONTAL('-', 3),
  TOP_LEFT('F', 5),
  TOP_RIGHT('7', 7),
  BOTTOM_LEFT('L', 11),
  BOTTOM_RIGHT('J', 13);

  private char label;
  private long baseTime;

  Trace(char label, long baseTime) {
    this.label = label;
    this.baseTime = baseTime;
  }

  public static Trace fromChar(char input) {
    for (Trace trace : Trace.values()) {
      if (trace.label == input) {
        return trace;
      }
    }
    return null;
  }

  public static Trace fromConnections(final Set<Connection> connections) {
    for (Trace trace : Trace.values()) {
      if (trace.getConnections().equals(connections)) {
        return trace;
      }
    }
    return null;
  }

  public char getLabel() {
    return label;
  }

  public long getBaseTime() {
    return baseTime;
  }

  public Set<Connection> getConnections() {
    return switch (this) {
      case VERTICAL -> Set.of(Connection.TOP, Connection.BOTTOM);
      case HORIZONTAL -> Set.of(Connection.LEFT, Connection.RIGHT);
      case TOP_LEFT -> Set.of(Connection.BOTTOM, Connection.RIGHT);
      case TOP_RIGHT -> Set.of(Connection.LEFT, Connection.BOTTOM);
      case BOTTOM_LEFT -> Set.of(Connection.TOP, Connection.RIGHT);
      case BOTTOM_RIGHT -> Set.of(Connection.TOP, Connection.LEFT);
    };
  }

  public boolean contains(final Connection connection) {
    return getConnections().contains(connection);
  }

  public static Trace getTraceFor(final Set<Connection> connections) {
    for (Trace trace : Trace.values()) {
      if (trace.getConnections().equals(connections)) {
        return trace;
      }
    }
    return null;
  }
}
