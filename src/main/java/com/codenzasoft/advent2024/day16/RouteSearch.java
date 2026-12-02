package com.codenzasoft.advent2024.day16;

import com.codenzasoft.advent2024.day6.Direction;
import com.codenzasoft.advent2024.day6.Position;
import java.util.*;

public class RouteSearch {

  private final Maze maze;

  public RouteSearch(Maze maze) {
    this.maze = maze;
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
