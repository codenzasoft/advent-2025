package com.codenzasoft.advent2026.day6;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jgrapht.Graph;
import org.jgrapht.Graphs;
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
}
