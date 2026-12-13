package com.codenzasoft.advent2026.day10;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.List;

public class Day10 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-10.txt");
    System.out.println("The answer to part 1 is: " + solvePart1(lines));
  }

  public static long solvePart1(List<String> lines) {
    final List<Region> regions = Region.parse(lines);
    return regions.stream().mapToLong(Region::sumShortestPaths).reduce((a, b) -> a * b).orElse(0);
  }
}
