package com.codenzasoft.advent2026.day10;

import com.codenzasoft.advent2024.day6.Direction;
import com.codenzasoft.advent2024.day6.Position;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record Region(
    int rows, int cols, Set<Position> crystals, Set<Position> shelters, Set<Position> robots) {

  public static List<Region> parse(List<String> lines) {
    List<List<String>> groups = new ArrayList<>();
    List<String> current = new ArrayList<>();
    for (final String line : lines) {
      if (line.trim().isEmpty()) {
        // start new region
        groups.add(current);
        current = new ArrayList<>();
      } else {
        // continue with region
        current.add(line);
      }
    }
    if (!current.isEmpty()) {
      groups.add(current);
    }
    return groups.stream().map(Region::parseRegion).toList();
  }

  public static Region parseRegion(List<String> lines) {
    final int rows = lines.size();
    final int cols = lines.getFirst().length();
    final Set<Position> crystals = new HashSet<>();
    final Set<Position> shelters = new HashSet<>();
    final Set<Position> robots = new HashSet<>();
    for (int i = 0; i < rows; i++) {
      final String line = lines.get(i);
      for (int j = 0; j < cols; j++) {
        final char c = line.charAt(j);
        final Position p = new Position(i, j);
        switch (c) {
          case '#':
            crystals.add(p);
            break;
          case '@':
            robots.add(p);
            break;
          case 'S':
            shelters.add(p);
            break;
          default:
            break;
        }
      }
    }
    return new Region(rows, cols, crystals, shelters, robots);
  }

  public boolean isShelter(Position position) {
    return shelters.contains(position);
  }

  public boolean isCrystal(Position position) {
    return crystals.contains(position);
  }

  public boolean isEmpty(Position position) {
    return !isShelter(position) && !isCrystal(position);
  }

  public int sumShortestPaths() {
    return robots().stream().map(this::shortestPath).mapToInt(i -> i).sum();
  }

  public int shortestPath(Position start) {
    return searchPathLengths(start).stream().mapToInt(i -> i).max().orElse(0);
  }

  public List<Path> buildShortestPaths(Position start) {
    final List<Path> paths = new ArrayList<>();
    buildPaths(start, paths, Path.with(start), new HashSet<>());
    return paths;
  }

  public List<Integer> searchPathLengths(final Position start) {
    final List<Integer> result = new ArrayList<>();
    searchForShelter(start, result, 0, new HashSet<>());
    return result;
  }

  private void searchForShelter(
      final Position position,
      final List<Integer> depths,
      final int depth,
      final Set<Position> visited) {
    if (visited.contains(position)) {
      return;
    }
    visited.add(position);
    if (isCrystal(position)) {
      return;
    }
    if (isShelter(position)) {
      depths.add(depth);
      return;
    }
    for (final Direction direction : Direction.values()) {
      searchForShelter(position.move(direction), depths, depth + 1, visited);
    }
  }

  private void buildPaths(
      final Position position,
      final List<Path> paths,
      final Path path,
      final Set<Position> visited) {
    if (visited.contains(position)) {
      return;
    }
    visited.add(position);
    if (isCrystal(position)) {
      return;
    }
    if (isShelter(position)) {
      if (paths.isEmpty() || path.length() <= minPathLength(paths)) {
        paths.add(path);
      }
      return;
    }
    for (final Direction direction : Direction.values()) {
      final Position nextPosition = position.move(direction);
      buildPaths(nextPosition, paths, path.add(nextPosition), visited);
    }
  }

  private int minPathLength(final List<Path> paths) {
    return paths.stream().mapToInt(Path::length).min().orElse(0);
  }
}
