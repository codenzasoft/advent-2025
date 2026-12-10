package com.codenzasoft.advent2026.day9;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.List;

public class Day9 {
  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-9.txt");
    System.out.println("The answer to part 1 is: " + solvePart1(lines));
  }

  static long solvePart1(List<String> lines) {
    final MainBoard board = MainBoard.parse(lines);
    final MainBoard output = BoardAnalyzer.analyze(board);
    return output.getTotalPrintTime();
  }
}
