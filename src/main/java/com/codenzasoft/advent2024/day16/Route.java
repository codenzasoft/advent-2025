package com.codenzasoft.advent2024.day16;

import com.codenzasoft.advent2024.day6.Position;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public record Route(List<Trajectory> trajectories, int cost, boolean hasExit)
    implements Comparable<Route> {

  public Route withExit(boolean hasExit) {
    return new Route(trajectories, cost, hasExit);
  }

  public Route addTrajectory(Trajectory trajectory) {
    int nextCost = cost + 1;
    if (!trajectories().isEmpty()) {
      final Trajectory prev = trajectories.getLast();
      if (!prev.heading().equals(trajectory.heading())) {
        nextCost += 1000;
      }
    }
    final List<Trajectory> newTrajectories = new ArrayList<>(trajectories);
    newTrajectories.add(trajectory);
    return new Route(List.copyOf(newTrajectories), nextCost, hasExit);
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

  @Override
  public int compareTo(Route o) {
    return Integer.compare(cost, o.cost);
  }
}
