package com.codenzasoft.advent2024.day16;

import com.codenzasoft.advent2024.day6.Direction;
import com.codenzasoft.advent2024.day6.Position;
import java.util.*;

public class RouteSearch {

  private final Maze maze;

  public RouteSearch(Maze maze) {
    this.maze = maze;
  }

  public TreeNode<Trajectory> buildRouteTree() {
    System.out.println("Building tree of routes...");
    final Map<Trajectory, TreeNode<Trajectory>> visited = new HashMap<>();
    final TreeNode<Trajectory> root =
        new TreeNode<>(new Trajectory(maze.origin(), maze.heading()), 0);
    final Route parents = new Route(List.of(), 0, false);
    searchRoute(root, visited, parents);
    return root;
  }

  private void searchRoute(
      final TreeNode<Trajectory> node,
      final Map<Trajectory, TreeNode<Trajectory>> visited,
      final Route parents) {
    if (node.getData().position().equals(maze.destination())) {
      node.setHasExit(true);
      System.out.println("Found route: " + node.getData().position());
    } else {
      final List<Trajectory> candidates = maze.possibleTrajectories(node.getData());
      if (candidates.isEmpty()) {
        // dead-end
        node.setHasExit(false);
        //        System.out.println("Dead end: " + node.getData().position());
      } else {
        for (Trajectory candidate : candidates) {
          if (!parents.containsPosition(candidate.position())) {
            // not a cycle
            final TreeNode<Trajectory> alreadyVisited = visited.get(candidate);
            if (alreadyVisited != null) {
              // we've already been on this branch
              if (alreadyVisited.hasExit()) {
                // don't keep longer routes
                //                System.out.println("Combine routes: " +
                // alreadyVisited.getData().position());
                node.addExistingChild(alreadyVisited);
              } else {
                //                System.out.println("Discarding longer route");
              }
            } else {
              final TreeNode<Trajectory> child = node.addChild(candidate);
              searchRoute(child, visited, parents.addTrajectory(candidate));
            }
          } else {
            //            System.out.println("Discarding cycle");
          }
        }
        node.setHasExit(node.getChildren().stream().anyMatch(TreeNode::hasExit));
      }
    }
    visited.put(node.getData(), node);
  }

  public List<Route> findRoutes2() {
    final List<Route> routes = new ArrayList<>();
    final Trajectory first = new Trajectory(maze.origin(), maze.heading());
    buildRoute(first, new Route(List.of(first), 0, false), routes);
    return routes;
  }

  private void buildRoute(
      final Trajectory trajectory, final Route route, final List<Route> routes) {
    if (!routes.isEmpty()) {
      final Route shortest = routes.getFirst();
      if (route.cost() > shortest.cost()) {
        // don't bother with longer routes
        return;
      }
    }
    if (trajectory.position().equals(maze.destination())) {
      // route with exit - add and sort so the shortest route is first
      routes.add(route.withExit(true));
      Collections.sort(routes);
    } else {
      final List<Trajectory> candidates = maze.possibleTrajectories(trajectory);
      if (candidates.isEmpty()) {
        // dead-end route (don't record it)
      } else {
        for (Trajectory candidate : candidates) {
          // avoid cycles in current route
          if (!route.containsPosition(candidate.position())) {
            buildRoute(candidate, route.addTrajectory(candidate), routes);
          }
        }
      }
    }
  }

  public List<Route> buildRoutesFromTree(final TreeNode<Trajectory> root) {
    System.out.println("Building routes from tree...");
    final List<Route> routes = new ArrayList<>();
    buildRoutesFromTree(root, routes, new Route(List.of(root.getData()), 0, false));
    Collections.sort(routes);
    return routes;
  }

  private void buildRoutesFromTree(
      final TreeNode<Trajectory> node, final List<Route> routes, final Route route) {
    if (!routes.isEmpty()) {
      final Route shortest = routes.getFirst();
      if (route.cost() > shortest.cost()) {
        // don't bother with longer routes
        System.out.println(
            "Discarding route "
                + route.trajectories().getLast().position()
                + " direction: "
                + route.trajectories().getLast().heading()
                + ",  cost: "
                + route.cost()
                + ", size: "
                + route.trajectories().size());
        return;
      }
    }
    if (node.getData().position().equals(maze.destination())) {
      System.out.println("Built Route");
      routes.add(route.withExit(true));
      Collections.sort(routes);
    } else {
      for (TreeNode<Trajectory> child : node.getChildren()) {
        if (child.hasExit() && !route.containsPosition(child.getData().position())) {
          buildRoutesFromTree(child, routes, route.addTrajectory(child.getData()));
        }
      }
    }
  }

  public long prioritySearch() {
    final PriorityQueue<Node> queue = new PriorityQueue<>();
    queue.offer(new Node(new Trajectory(maze.origin(), maze.heading()), 0));
    final Map<Trajectory, Node> seen = new HashMap<>();
    final Set<Position> tiles = new HashSet<>();
    while (!queue.isEmpty()) {
      final Node node = queue.poll();
      tiles.add(node.trajectory().position());
      final long currCost = node.cost();
      final Node alreadySeen = seen.get(node.trajectory());
      if (alreadySeen == null || currCost <= alreadySeen.cost()) {
        final Position currPosition = node.trajectory().position();
        if (currPosition.equals(maze.destination())) {
          System.out.println("SIZE: " + tiles.size());
          return currCost;
        }
        final Direction currDirection = node.trajectory().heading();
        final Position nextPosition = currPosition.move(currDirection);
        if (!maze.isWall(nextPosition)) {
          final Node ahead = new Node(new Trajectory(nextPosition, currDirection), currCost + 1);
          queue.offer(ahead);
        }
        attemptTurn(node, currDirection.turnLeft()).ifPresent(queue::offer);
        attemptTurn(node, currDirection.turnRight()).ifPresent(queue::offer);
        seen.put(node.trajectory(), node);
      }
    }
    return -1;
  }

  private Optional<Node> attemptTurn(final Node node, final Direction direction) {
    final Position currPosition = node.trajectory().position();
    final Position nextPosition = currPosition.move(direction);
    if (!maze.isWall(nextPosition)) {
      return Optional.of(new Node(new Trajectory(currPosition, direction), node.cost() + 1000));
    }
    return Optional.empty();
  }
}
