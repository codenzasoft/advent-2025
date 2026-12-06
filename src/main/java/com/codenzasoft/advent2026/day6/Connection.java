package com.codenzasoft.advent2026.day6;

import com.codenzasoft.advent2024.day6.Position;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.Graphs;
import org.jgrapht.alg.shortestpath.BFSShortestPath;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;

public record Connection(int from, int to) {

  public static List<Connection> parse(List<String> input) {
    final List<Connection> result = new ArrayList<>();
    for (final String line : input) {
      final String[] lightAndList = line.split("-");
      final String[] list = lightAndList[1].split(",");
      final int from = Integer.parseInt(lightAndList[0]);
      for (final String to : list) {
        final int toInt = Integer.parseInt(to);
        result.add(new Connection(from, toInt));
      }
    }
    return result;
  }

  public static Graph<Integer, DefaultEdge> toGraph(List<Connection> connections) {
    final Graph<Integer, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);
    final List<Integer> vertices =
        connections.stream().flatMap(c -> Stream.of(c.from(), c.to())).distinct().toList();
    for (Integer vertex : vertices) {
      graph.addVertex(vertex);
    }
    for (Connection connection : connections) {
      graph.addEdge(connection.from, connection.to);
    }
    return graph;
  }

  public static Optional<Integer> findCenter(final Graph<Integer, DefaultEdge> graph) {
    Graph<Integer, DefaultEdge> copy = new SimpleGraph<>(DefaultEdge.class);
    Graphs.addGraph(copy, graph);
    Map<Integer, List<Integer>> degrees = getDegrees(copy);
    List<Integer> degree4 = degrees.getOrDefault(4, List.of());
    while (degree4.size() > 1) {
      for (Map.Entry<Integer, List<Integer>> entry : degrees.entrySet()) {
        final int degree = entry.getKey();
        final List<Integer> nodes = entry.getValue();
        if (degree < 4) {
          for (Integer node : nodes) {
            copy.removeVertex(node);
          }
        }
      }
      degrees = getDegrees(copy);
      degree4 = degrees.getOrDefault(4, List.of());
    }
    if (degree4.isEmpty()) {
      return Optional.empty();
    } else {
      return Optional.of(degree4.getFirst());
    }
  }

  private static Map<Integer, List<Integer>> getDegrees(final Graph<Integer, DefaultEdge> graph) {
    return graph.vertexSet().stream().collect(Collectors.groupingBy(graph::degreeOf));
  }

  public static List<Integer> findCorners(final Graph<Integer, DefaultEdge> graph) {
    final Map<Integer, List<Integer>> degrees = getDegrees(graph);
    return degrees.getOrDefault(2, List.of());
  }

  public static GraphPath<Integer, DefaultEdge> getShortestPath(
      final Graph<Integer, DefaultEdge> graph, final int from, final int to) {
    return BFSShortestPath.findPathBetween(graph, from, to);
  }

  public static SquareGrid<Integer> buildSquareGrid(final Graph<Integer, DefaultEdge> graph) {
    final List<Integer> corners = findCorners(graph);
    final Integer anchor = corners.removeFirst();
    final List<GraphPath<Integer, DefaultEdge>> paths =
        corners.stream()
            .map(c -> getShortestPath(graph, anchor, c))
            .sorted(Comparator.comparing(GraphPath::getLength))
            .toList();
    final int sideLength = paths.getFirst().getLength() + 1;
    final Integer topRightCorner = paths.getFirst().getEndVertex();
    final Integer bottomRightCorner = paths.get(2).getEndVertex();
    final GraphPath<Integer, DefaultEdge> leftSide = paths.get(1);
    final GraphPath<Integer, DefaultEdge> rightSide =
        getShortestPath(graph, topRightCorner, bottomRightCorner);
    final Position centre = new Position(sideLength / 2, sideLength / 2);
    final SquareGrid<Integer> grid = new SquareGrid<>(centre, sideLength);
    for (int row = 0; row < sideLength; row++) {
      final int from = leftSide.getVertexList().get(row);
      final int to = rightSide.getVertexList().get(row);
      final GraphPath<Integer, DefaultEdge> path = getShortestPath(graph, from, to);
      for (int col = 0; col < sideLength; col++) {
        grid.add(new Position(row, col), path.getVertexList().get(col));
      }
    }
    return grid;
  }
}
