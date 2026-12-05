package com.codenzasoft.advent2026.day4;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.List;

public class Day4 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-4.txt");
    System.out.println("The answer to part 1 is: " + solvePart1(lines));
    System.out.println("The answer to part 2 is: " + solvePart2(lines));
  }

  static int solvePart1(List<String> lines) {
    int sum = 0;
    for (String line : lines) {
      final BarCode barCode = new BarCode(line);
      sum += barCode.findMinBucket().length();
    }
    return sum;
  }

  static int solvePart2(List<String> lines) {
    final String code = String.join("", lines);
    final BarCode barCode = new BarCode(code);
    return barCode.findMinBucket().length();
  }
}
