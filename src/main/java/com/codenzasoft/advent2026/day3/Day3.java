package com.codenzasoft.advent2026.day3;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.List;

public class Day3 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-3.txt");
    System.out.println("The answer to part 1 is: " + solvePart1(lines));
  }

  public static int solvePart1(List<String> lines) {
    final SquareMap map = SquareMap.parse(lines);
    final List<Square> squares = map.findAllHorizontalSquares();
    return squares.size();
  }
}
