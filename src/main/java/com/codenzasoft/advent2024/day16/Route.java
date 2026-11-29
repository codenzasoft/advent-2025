package com.codenzasoft.advent2024.day16;

import com.codenzasoft.advent2024.day6.Position;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record Route(List<Trajectory> trajectories, boolean hasExit) {

  public Route withExit(boolean hasExit) {
    return new Route(trajectories, hasExit);
  }

  public Route addTrajectory(Trajectory trajectory) {
    final List<Trajectory> newTrajectories = new ArrayList<>(trajectories);
    newTrajectories.add(trajectory);
    return new Route(List.copyOf(newTrajectories), hasExit);
  }

  public Route addAll(List<Trajectory> trajectories) {
    final List<Trajectory> newTrajectories = new ArrayList<>(trajectories);
    newTrajectories.addAll(trajectories);
    return new Route(List.copyOf(newTrajectories), hasExit);
  }

  public Route subRoute(Trajectory trajectory) {
    final int index = trajectories.indexOf(trajectory);
    if (index >= 0) {
      return new Route(trajectories.subList(index, trajectories.size()), hasExit);
    }
    return new Route(List.of(), false);
  }

  public boolean contains(Trajectory trajectory) {
    return trajectories.contains(trajectory);
  }

  public Optional<Trajectory> findTrajectory(Position position) {
    return trajectories.stream()
        .filter(trajectory -> trajectory.position().equals(position))
        .findFirst();
  }

  public long cost() {
    long cost = 0;
    Trajectory prev = null;
    for (Trajectory trajectory : trajectories) {
      if (prev == null) {
        cost++;
      } else {
        if (prev.heading().equals(trajectory.heading())) {
          cost++;
        } else {
          cost += 1001;
        }
      }
      prev = trajectory;
    }
    return cost;
  }
}
