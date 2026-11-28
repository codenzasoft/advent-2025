package com.codenzasoft.advent2024.day16;

import java.util.ArrayList;
import java.util.List;

public record Route(List<Trajectory> trajectories) {

  public Route addTrajectory(Trajectory trajectory) {
    final List<Trajectory> newTrajectories = new ArrayList<>(trajectories);
    newTrajectories.add(trajectory);
    return new Route(List.copyOf(newTrajectories));
  }
}
