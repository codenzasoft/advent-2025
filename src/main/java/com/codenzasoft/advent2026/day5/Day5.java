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

    // single buttons
    distinctValues.addAll(distinctValues(buttons, 1));

    // Iterate over button permutations of size 2
    distinctValues.addAll(distinctValues(buttons, 2));

    // Iterate over button permutations of size 3
    distinctValues.addAll(distinctValues(buttons, 3));

    return distinctValues.stream().mapToLong(l -> l).sum();
  }

  public static Set<Long> distinctValues(final List<Button> buttons, final int choose) {
    final Set<Long> distinctValues = new HashSet<>();
    final Iterator<List<Button>> combinations =
        Generator.permutation(buttons).withRepetitions(choose).iterator();
    while (combinations.hasNext()) {
      final List<Button> combination = combinations.next();
      final Long result = apply(0, combination);
      distinctValues.add(result);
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
}
