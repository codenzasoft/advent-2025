package com.codenzasoft.advent2026.day7;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.List;

public class Day7 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-7.txt");
    System.out.println("The answer to part 1 is: " + solvePart1(lines));
    System.out.println("The answer to part 2 is: " + solvePart2(lines));
  }

  public static Coordinates solvePart1(List<String> lines) {
    final ShovelMap map = new ShovelMap(ShovelMap.parse(lines));
    return map.find("SHOVEL");
  }

  public static Coordinates solvePart2(List<String> lines) {
    final List<MapInstruction> instructions = ShovelMap.parse(lines);
    //    final List<MapInstruction> flattened = ShovelMap.flatten(instructions);
    final ShovelMap map = new ShovelMap(instructions);
    return map.find("X");
  }
}
