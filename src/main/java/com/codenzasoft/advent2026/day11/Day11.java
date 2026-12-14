package com.codenzasoft.advent2026.day11;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.List;

public class Day11 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-11.txt");
    System.out.println("The answer to part 1 is: " + solvePart1(lines));
  }

  public static long solvePart1(List<String> lines) {
    final List<Instruction> instructions = lines.stream().map(Instruction::parse).toList();
    Accumulator accumulator = new Accumulator(2026);
    for (Instruction instruction : instructions) {
      accumulator = instruction.execute(accumulator);
    }
    return accumulator.value();
  }
}
