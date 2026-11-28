package com.codenzasoft.advent2024.day16;

import java.util.*;

public class RouteSearch {

  private final Maze maze;

  public RouteSearch(Maze maze) {
    this.maze = maze;
  }

  public TreeNode<Trajectory> findRoutes() {
    final Map<Trajectory, TreeNode<Trajectory>> visited = new HashMap<>();
    final TreeNode<Trajectory> root =
        new TreeNode<>(new Trajectory(maze.origin(), maze.heading()), 0);
    searchRoute(root, visited);
    return root;
  }

  private void searchRoute(
      final TreeNode<Trajectory> node, final Map<Trajectory, TreeNode<Trajectory>> visited) {
    if (node.getData().position().equals(maze.destination())) {
      node.setHasExit(true);
      System.out.println("Found route: " + node.getData().position());
    } else {
      final List<Trajectory> candidates = maze.possibleTrajectories(node.getData());
      if (candidates.isEmpty()) {
        // dead-end
        node.setHasExit(false);
        System.out.println("Dead end: " + node.getData().position());
      } else {
        for (Trajectory candidate : candidates) {
          System.out.println("Visiting: " + candidate.position());
          final TreeNode<Trajectory> alreadyVisited = visited.get(candidate);
          if (alreadyVisited != null
              && alreadyVisited.getData().heading().equals(candidate.heading())) {
            if (node.hasExit()) {
              node.addExistingChild(alreadyVisited);
            }
          } else {
            final TreeNode<Trajectory> child = node.addChild(candidate);
            visited.put(candidate, node);
            searchRoute(child, visited);
          }
        }
        node.setHasExit(node.getChildren().stream().anyMatch(TreeNode::hasExit));
      }
    }
  }

  public List<Route> buildRoutes(final TreeNode<Trajectory> root) {
    final List<Route> routes = new ArrayList<>();
    costRoutes(root, routes, new Route(List.of()));
    return routes;
  }

  private void costRoutes(
      final TreeNode<Trajectory> node, final List<Route> routes, final Route route) {
    if (node.getData().position().equals(maze.destination())) {
      routes.add(route);
    } else {
      for (TreeNode<Trajectory> child : node.getChildren()) {
        if (child.hasExit()) {
          costRoutes(child, routes, route.addTrajectory(child.getData()));
        }
      }
    }
  }
}
