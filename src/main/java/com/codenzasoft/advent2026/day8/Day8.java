package com.codenzasoft.advent2026.day8;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.List;

public class Day8 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-8.txt");
    System.out.println("The answer to part 1 is: " + solvePart1(lines));
  }

  static String solvePart1(List<String> lines) {
    final PasswordSpecification spec = PasswordSpecification.parse(lines);
    return spec.generatePassword();
  }
}
