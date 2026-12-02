package com.codenzasoft.advent2024.day16;

import com.codenzasoft.advent2024.day6.Position;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public record Route(int id, List<Trajectory> trajectories, int cost, boolean hasExit)
    implements Comparable<Route> {

  public Route withExit(boolean hasExit) {
    return new Route(id, trajectories, cost, hasExit);
  }

  public Route addTrajectory(Trajectory trajectory) {
    int nextCost = cost;
    if (!trajectories().isEmpty()) {
      final Trajectory prev = trajectories.getLast();
      if (!prev.heading().equals(trajectory.heading())) {
        nextCost += 1000;
      }
      if (!prev.position().equals(trajectory.position())) {
        nextCost++;
      }
    }
    final List<Trajectory> newTrajectories = new ArrayList<>(trajectories);
    newTrajectories.add(trajectory);
    return new Route(id, List.copyOf(newTrajectories), nextCost, hasExit);
  }

  public boolean contains(Trajectory trajectory) {
    return trajectories.contains(trajectory);
  }

  public boolean containsPosition(Position position) {
    return trajectories.stream()
        .map(Trajectory::position)
        .collect(Collectors.toSet())
        .contains(position);
  }

  public Optional<Trajectory> findTrajectory(Position position) {
    return trajectories.stream()
        .filter(trajectory -> trajectory.position().equals(position))
        .findFirst();
  }

  /**
   * Adds the trajectory iff it follows the current trajectory or is a 90-degree turn from the
   * current trajectory (in the same position).
   *
   * @param trajectory A {@link Trajectory} to add
   * @return A {@link Route} with the newly added {@link Trajectory} or the same {@link Route} if
   *     unable to add it
   */
  public Optional<Route> maybeAdd(final Trajectory trajectory) {
    if (trajectories().isEmpty()) {
      return Optional.of(new Route(id, List.copyOf(trajectories), cost, hasExit));
    }
    final Trajectory prev = trajectories.getLast();
    if (prev.position().equals(trajectory.position())
        && (prev.heading().equals(trajectory.heading().turnLeft())
            || prev.heading().equals(trajectory.heading().turnRight()))) {
      final List<Trajectory> newTrajectories = new ArrayList<>(trajectories());
      newTrajectories.add(trajectory);
      return Optional.of(new Route(id, List.copyOf(newTrajectories), cost + 1000, hasExit));
    }
    if (prev.position().move(prev.heading()).equals(trajectory.position())
        && trajectory.heading().equals(prev.heading())) {
      final List<Trajectory> newTrajectories = new ArrayList<>(trajectories());
      newTrajectories.add(trajectory);
      return Optional.of(new Route(id, List.copyOf(newTrajectories), cost + 1, hasExit));
    }
    return Optional.empty();
  }

  @Override
  public int compareTo(Route o) {
    return Integer.compare(cost, o.cost);
  }
}
