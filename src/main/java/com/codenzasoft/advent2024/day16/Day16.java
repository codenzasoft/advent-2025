package com.codenzasoft.advent2024.day16;

import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.List;

public class Day16 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2024/input-day-16.txt");
    System.out.println("The answer to part 1 (min cost) is: " + new Day16().solvePart1(lines));
  }

  public int solvePart1(List<String> lines) {
    final Maze maze = Maze.parse(lines);
    final RouteSearch search = new RouteSearch(maze);
    final TreeNode<Trajectory> root = search.buildRouteTree();
    final List<Route> sorted = search.buildRoutesFromTree(root);
    return sorted.getFirst().cost();
  }
}
