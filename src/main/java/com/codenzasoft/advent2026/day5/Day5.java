package com.codenzasoft.advent2026.day5;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.*;
import org.paukov.combinatorics3.Generator;

public class Day5 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-5.txt");
    System.out.println("The answer to part 1 is: " + Day5.solvePart1(lines.getFirst()));
  }

  public static long solvePart1(String input) {
    final List<Button> buttons = Button.parse(input);
    final Set<Long> distinctValues = new HashSet<>();

    for (int choose = 1; choose <= 3; choose++) {
      distinctValues.addAll(distinctValues(buttons, choose, Long.MAX_VALUE));
    }

    return distinctValues.stream().mapToLong(l -> l).sum();
  }

  public static long solvePart2(String input) {
    final List<Button> buttons = Button.parse(input);
    final Set<Long> distinctValues = new HashSet<>();

    int choose = 0;
    boolean additions = true;
    while (additions) {
      choose++;
      final int before = distinctValues.size();
      distinctValues.addAll(distinctValues(buttons, choose, 9999));
      final int after = distinctValues.size();
      System.out.println("Choose: " + choose + " before: " + before + " after: " + after);
      additions = distinctValues.size() > before;
    }

    return distinctValues.stream().mapToLong(l -> l).sum();
  }

  public static Set<Long> distinctValues(final List<Button> buttons, final int choose, long limit) {
    final Set<Long> distinctValues = new HashSet<>();
    final Iterator<List<Button>> combinations =
        Generator.permutation(buttons).withRepetitions(choose).iterator();
    while (combinations.hasNext()) {
      final List<Button> combination = combinations.next();
      final Optional<Long> result = applyWithLimit(0, combination, limit);
      result.ifPresent(distinctValues::add);
    }
    return distinctValues;
  }

  public static long apply(final long value, final List<Button> buttons) {
    long result = value;
    for (Button button : buttons) {
      result = button.apply(result);
    }
    return result;
  }

  public static Optional<Long> applyWithLimit(
      final long value, final List<Button> buttons, final long limit) {
    long result = value;
    for (Button button : buttons) {
      result = button.apply(result);
      if (result > limit) {
        return Optional.empty();
      }
    }
    return Optional.of(result);
  }
}
