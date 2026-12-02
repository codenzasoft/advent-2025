package com.codenzasoft.advent2024.day16;

import com.codenzasoft.advent2024.day6.Direction;
import com.codenzasoft.advent2024.day6.Position;
import java.util.*;

public record Maze(
    int rows,
    int cols,
    Position origin,
    Direction heading,
    Position destination,
    Set<Position> walls) {

  public static Maze parse(List<String> input) {
    Position origin = null;
    Position destination = null;
    Set<Position> walls = new HashSet<>();
    int row = 0;
    for (String line : input) {
      int col = 0;
      for (char ch : line.toCharArray()) {
        final Position position = new Position(row, col);
        switch (ch) {
          case '#':
            walls.add(position);
            break;
          case 'S':
            origin = position;
            break;
          case 'E':
            destination = position;
            break;
        }
        col++;
      }
      row++;
    }
    return new Maze(
        input.size(), input.getFirst().length(), origin, Direction.RIGHT, destination, walls);
  }

  public List<Trajectory> possibleTrajectories(final Trajectory trajectory) {
    final List<Trajectory> possibilities = new ArrayList<>();
    final Position position = trajectory.position();
    attemptTrajectory(position, trajectory.heading(), possibilities);
    attemptTrajectory(position, trajectory.heading().turnRight(), possibilities);
    attemptTrajectory(position, trajectory.heading().turnLeft(), possibilities);
    return possibilities;
  }

  private void attemptTrajectory(
      final Position position,
      final Direction direction,
      final List<Trajectory> possibleTrajectories) {
    final Position possible = position.move(direction);
    if (!isWall(possible)) {
      possibleTrajectories.add(new Trajectory(possible, direction));
    }
  }

  public boolean isWall(final Position position) {
    return walls.contains(position);
  }

  public String toString() {
    return routeString(new Route(0, List.of(), 0, false));
  }

  public String routeString(final Route route) {
    final StringBuilder builder = new StringBuilder();
    if (!route.trajectories().isEmpty()) {
      builder.append("Cost: ").append(route.cost()).append("\n");
    }
    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        final Position position = new Position(row, col);
        final Optional<Trajectory> trajectory = route.findTrajectory(position);
        if (isWall(position)) {
          builder.append("#");
        } else if (origin().equals(position)) {
          builder.append("S");
        } else if (destination().equals(position)) {
          builder.append("E");
        } else if (trajectory.isPresent()) {
          builder.append(trajectory.get().heading().symbol());
        } else {
          builder.append(".");
        }
      }
      builder.append("\n");
    }
    return builder.toString();
  }
}
