package com.codenzasoft.advent2024.day6;

import com.codenzasoft.advent2026.day6.GridTrilateration;

public record Position(int row, int col) implements Comparable<Position> {

  public Position move(Direction direction) {
    return new Position(row + direction.rowInc(), col + direction.colInc());
  }

  public Position move(Direction direction, int length) {
    return new Position(row + direction.rowInc() * length, col + direction.colInc() * length);
  }

  public int compareTo(final Position o) {
    if (this.row == o.row) {
      return Integer.compare(this.col, o.col);
    }
    return Integer.compare(this.row, o.row);
  }

  public Position minus(final Position o) {
    return new Position(row - o.row, col - o.col);
  }

  public Position plus(final Position o) {
    return new Position(row + o.row, col + o.col);
  }

  public Position rotate90Clockwise() {
    return new Position(col, -row);
  }

  public double hypotenuseLength() {
    return Math.sqrt(row * row + col * col);
  }

  public GridTrilateration.GridPoint toGridPoint() {
    return new GridTrilateration.GridPoint(row, col);
  }
}
