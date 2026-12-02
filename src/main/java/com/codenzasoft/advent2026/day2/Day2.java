package com.codenzasoft.advent2026.day2;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day2 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-2.txt");
    System.out.println("The answer to part 1 is: " + Day2.solvePart1(lines.getFirst()));
    System.out.println("The answer to part 2 is: " + Day2.solvePart2(lines.getFirst()));
  }

  public static int solvePart1(String line) {
    int distance = 0;
    Color from = Color.RED;
    for (int i = 0; i < line.length(); i++) {
      Color to = Color.from(line.charAt(i));
      distance += from.distance(to);
      from = to;
    }
    return distance;
  }

  public static int solvePart2(String line) {
    return solvePart1(maximizeDistance(line));
  }

  public static String maximizeDistance(String line) {
    final List<Color> order = new ArrayList<>();
    Color color = Color.RED;
    while (!order.contains(color)) {
      order.add(color);
      color = color.prev();
    }
    final Map<Color, Long> occurrences = occurrenceCounts(line);
    final StringBuilder builder = new StringBuilder();
    for (final Color c : order) {
      final Long count = occurrences.get(c);
      if (count != null) {
        final int occurrence = count.intValue();
        builder.append(String.valueOf(c.character()).repeat(Math.max(0, occurrence)));
      }
    }
    return builder.toString();
  }

  public static Map<Color, Long> occurrenceCounts(String line) {
    return line.chars()
        .mapToObj(c -> (char) c)
        .map(Color::from)
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
  }
}
