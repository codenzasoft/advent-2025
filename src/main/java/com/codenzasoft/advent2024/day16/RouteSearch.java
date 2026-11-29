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
    visited.put(node.getData(), node);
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
          //          System.out.println("Visiting: " + candidate.position());
          final TreeNode<Trajectory> alreadyVisited = visited.get(candidate);
          if (alreadyVisited != null) {
            if (alreadyVisited.hasExit()) {
              node.addExistingChild(alreadyVisited);
            }
          } else {
            final TreeNode<Trajectory> child = node.addChild(candidate);
            searchRoute(child, visited);
          }
        }
        node.setHasExit(node.getChildren().stream().anyMatch(TreeNode::hasExit));
      }
    }
  }

  public List<Route> findRoutes2() {
    final List<Route> routes = new ArrayList<>();
    final Trajectory first = new Trajectory(maze.origin(), maze.heading());
    findRoutes(first, new Route(List.of(first), 0, false), routes);
    return routes;
  }

  private void findRoutes(
      final Trajectory trajectory, final Route route, final List<Route> routes) {
    if (trajectory.position().equals(maze.destination())) {
      // route with exit
      routes.add(route.withExit(true));
      //      System.out.println("Found exit: " + trajectory.position());
    } else {
      final List<Trajectory> candidates = maze.possibleTrajectories(trajectory);
      if (candidates.isEmpty()) {
        // dead-end route
        routes.add(route);
        //        System.out.println("Dead end: " + trajectory.position());
      } else {
        for (Trajectory candidate : candidates) {
          //          System.out.println("Visiting: " + candidate.position());
          // avoid cycles in current route
          if (!route.contains(candidate)) {
            //            final Optional<Route> maybeVisited = findExistingRoute(candidate, routes);
            //            if (maybeVisited.isPresent()) {
            //              final Route alreadyVisited = maybeVisited.get();
            //              final Route combinedRoute =
            //                  route
            //                      .addAll(alreadyVisited.subRoute(candidate).trajectories())
            //                      .withExit(alreadyVisited.hasExit());
            //              routes.add(combinedRoute);
            //            } else {
            findRoutes(candidate, route.addTrajectory(candidate), routes);
            //            }
          }
        }
      }
    }
  }

  private Optional<Route> findExistingRoute(final Trajectory trajectory, List<Route> routes) {
    return routes.stream().filter(route -> route.contains(trajectory)).findFirst();
  }

  public List<Route> buildRoutes(final TreeNode<Trajectory> root) {
    final List<Route> routes = new ArrayList<>();
    buildRoutes(root, routes, new Route(List.of(), 0, false));
    return routes;
  }

  private void buildRoutes(
      final TreeNode<Trajectory> node, final List<Route> routes, final Route route) {
    if (node.getData().position().equals(maze.destination())) {
      routes.add(route);
    } else {
      for (TreeNode<Trajectory> child : node.getChildren()) {
        if (child.hasExit()) {
          buildRoutes(child, routes, route.addTrajectory(child.getData()));
        }
      }
    }
  }
}
