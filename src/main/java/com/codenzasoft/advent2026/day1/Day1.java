package com.codenzasoft.advent2026.day1;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-1.txt");
    System.out.println("The answer to part 1 is: " + part1(lines));
    System.out.println("The answer to part 2 is: " + part2(lines));
  }

  public static Map<Long, Integer> buildOccurrences(List<String> lines) {
    Map<Long, Integer> occurrences = new HashMap<>();
    for (String line : lines) {
      final long key = Long.parseLong(line);
      final int curr = occurrences.getOrDefault(key, 0);
      occurrences.put(key, curr + 1);
    }
    return occurrences;
  }

  public static long part1(List<String> input) {
    final Map<Long, Integer> occurrences = buildOccurrences(input);
    return solveWith(
        occurrences, Comparator.comparing(Map.Entry<Long, Integer>::getValue).reversed());
  }

  public static long part2(List<String> input) {
    final Map<Long, Integer> occurrences = buildOccurrences(input);
    return solveWith(occurrences, Comparator.comparing(Map.Entry<Long, Integer>::getValue));
  }

  public static <V> long solveWith(
      Map<Long, V> occurrences, Comparator<Map.Entry<Long, V>> comparator) {
    final List<Map.Entry<Long, V>> sorted =
        occurrences.entrySet().stream().sorted(comparator).toList();
    final long first = sorted.get(0).getKey();
    final long second = sorted.get(1).getKey();
    final long third = sorted.get(2).getKey();
    return first * second * third;
  }
}
