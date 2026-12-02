package com.codenzasoft.advent2026.day2;

import com.codenzasoft.advent2025.PuzzleHelper;

import java.util.List;

public class Day2 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-2.txt");
    System.out.println("The answer to part 1 is: " + Day2.solvePart1(lines));
  }

  public static int solvePart1(List<String> lines) {
    int distance = 0;
    Color from = Color.RED;
    for (String line : lines) {
      for (int i = 0; i < line.length(); i++) {
        Color to = Color.from(line.charAt(i));
        distance += from.distance(to);
        from = to;
      }
    }
    return distance;
  }
}
