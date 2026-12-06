package com.codenzasoft.advent2026.day6;

import com.codenzasoft.advent2024.day6.Position;

public class GridTrilateration {

  public static class GridPoint {
    public final double row;
    public final double col;

    public GridPoint(double row, double col) {
      this.row = row;
      this.col = col;
    }

    public Position toPosition() {
      return new Position(Double.valueOf(row).intValue(), Double.valueOf(col).intValue());
    }

    @Override
    public String toString() {
      return String.format("(row: %.4f, col: %.4f)", row, col);
    }
  }

  public static GridPoint findCenter(
      GridPoint p1, double r1, GridPoint p2, double r2, GridPoint p3, double r3) {
    // Treat col as x, and row as y
    double A = 2 * (p2.col - p1.col);
    double B = 2 * (p2.row - p1.row);
    double C =
        Math.pow(r1, 2)
            - Math.pow(r2, 2)
            - Math.pow(p1.col, 2)
            + Math.pow(p2.col, 2)
            - Math.pow(p1.row, 2)
            + Math.pow(p2.row, 2);

    double D = 2 * (p3.col - p2.col);
    double E = 2 * (p3.row - p2.row);
    double F =
        Math.pow(r2, 2)
            - Math.pow(r3, 2)
            - Math.pow(p2.col, 2)
            + Math.pow(p3.col, 2)
            - Math.pow(p2.row, 2)
            + Math.pow(p3.row, 2);

    double denominator = (A * E) - (B * D);

    if (Math.abs(denominator) < 1e-9) {
      throw new IllegalArgumentException(
          "Grid points are collinear; unique center cannot be found.");
    }

    double col = (C * E - F * B) / denominator;
    double row = (A * F - C * D) / denominator;

    return new GridPoint(row, col);
  }
}
