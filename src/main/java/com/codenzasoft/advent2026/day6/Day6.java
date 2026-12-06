package com.codenzasoft.advent2026.day6;

import com.codenzasoft.advent2024.day6.Position;
import com.codenzasoft.advent2025.PuzzleHelper;
import java.util.List;
import java.util.Map;
import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;

public class Day6 {

  public static void main(String[] args) {
    List<String> lines = PuzzleHelper.getInputLines("2026/input-day-6.txt");
    System.out.println("The answer to part 1 is: " + solvePart1(lines));
    System.out.println("The answer to part 2 is: " + solvePart2(lines));
  }

  public static int solvePart1(List<String> lines) {
    final List<Connection> connections = Connection.parse(lines);
    final Graph<Integer, DefaultEdge> graph = Connection.toGraph(connections);
    return Connection.findCenter(graph).orElse(-1);
  }

  public static Position solvePart2(List<String> lines) {
    final List<Connection> connections = Connection.parse(lines);
    final Graph<Integer, DefaultEdge> graph = Connection.toGraph(connections);
    final SquareGrid<Integer> grid = Connection.buildSquareGrid(graph);
    final SquareGrid<Integer> oriented =
        grid.reorient(
            Map.of(1, new Position(47, 30), 2, new Position(29, 59), 3, new Position(56, 35)));
    return oriented.findPosition(2026);
  }
}
