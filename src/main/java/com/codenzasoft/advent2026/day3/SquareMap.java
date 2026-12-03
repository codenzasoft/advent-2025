package com.codenzasoft.advent2026.day3;

import com.codenzasoft.advent2024.day6.Position;
import java.util.*;

public record SquareMap(int rowCount, int colCount, Set<Position> corners) {

  public static SquareMap parse(List<String> input) {
    final int rowCount = input.size();
    final int colCount = input.getFirst().length();
    final Set<Position> corners = new HashSet<>();
    for (int row = 0; row < rowCount; row++) {
      final String line = input.get(row);
      for (int col = 0; col < colCount; col++) {
        final char ch = line.charAt(col);
        if (ch == '#') {
          corners.add(new Position(row, col));
        }
      }
    }
    return new SquareMap(rowCount, colCount, corners);
  }

  public List<Square> findAllHorizontalSquares() {
    final List<Square> squares = new ArrayList<>();
    for (int row = 0; row < rowCount(); row++) {
      for (int col = 0; col < colCount(); col++) {
        final Position tl = new Position(row, col);
        if (isCorner(tl)) {
          for (int nextCol = col + 1; nextCol < colCount(); nextCol++) {
            final Position tr = new Position(row, nextCol);
            if (isCorner(tr)) {
              final Square square = new Square(tl, tr);
              if (isCorner(square.bottomLeft()) && isCorner(square.bottomRight())) {
                squares.add(square);
              }
            }
          }
        }
      }
    }
    return squares;
  }

  public List<Square> findAllSquares() {
    final List<Square> squares = new ArrayList<>();
    for (int row = 0; row < rowCount(); row++) {
      for (int col = 0; col < colCount(); col++) {
        final Position tl = new Position(row, col);
        if (isCorner(tl)) {
          for (int subRow = row; subRow < rowCount(); subRow++) {
            for (int subcol = col + 1; subcol < colCount(); subcol++) {
              final Position tr = new Position(subRow, subcol);
              if (isCorner(tr)) {
                final Square square = new Square(tl, tr);
                if (isCorner(square.bottomLeft()) && isCorner(square.bottomRight())) {
                  squares.add(square);
                }
              }
            }
          }
        }
      }
    }
    return squares;
  }

  public boolean isCorner(Position position) {
    return corners().contains(position);
  }
}
