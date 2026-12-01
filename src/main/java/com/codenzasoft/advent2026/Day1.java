package com.codenzasoft.advent2026;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-1.txt");
    System.out.println("The answer to part 1 is: " + part1(lines));
  }

  public static long part1(List<String> input) {
    final Map<Long, Integer> occurrences = new HashMap<>();
    for (String line : input) {
      final long key = Long.parseLong(line);
      final int curr = occurrences.getOrDefault(key, 0);
      occurrences.put(key, curr + 1);
    }
    final List<Map.Entry<Long, Integer>> sorted =
        occurrences.entrySet().stream()
            .sorted(Comparator.comparing(Map.Entry<Long, Integer>::getValue).reversed())
            .toList();
    final long first = sorted.get(0).getKey();
    final long second = sorted.get(1).getKey();
    final long third = sorted.get(2).getKey();
    return first * second * third;
  }
}
