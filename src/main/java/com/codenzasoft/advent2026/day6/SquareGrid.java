package com.codenzasoft.advent2026.day6;

import com.codenzasoft.advent2024.day6.Position;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SquareGrid<T> {

  private final int size;
  private final Position centre;
  private final Map<Position, T> grid = new HashMap<>();

  public SquareGrid(Position centre, int size) {
    this.size = size;
    this.centre = centre;
  }

  public void add(Position position, T value) {
    grid.put(position, value);
  }

  public int size() {
    return size;
  }

  public T get(Position position) {
    return grid.get(position);
  }

  public String toString() {
    final StringBuilder builder = new StringBuilder();
    for (int row = 0; row < size; row++) {
      for (int col = 0; col < size; col++) {
        builder.append(get(new Position(row, col)));
        if (col < size - 1) {
          builder.append("-");
        }
      }
      builder.append("\n");
    }
    return builder.toString();
  }

  public SquareGrid<T> rotate90Clockwise() {
    final SquareGrid<T> rotated = new SquareGrid<>(centre, size);
    for (Map.Entry<Position, T> entry : grid.entrySet()) {
      final Position p = entry.getKey();
      final int deltaR = p.row() - centre.row();
      final int deltaC = p.col() - centre.col();
      final T data = get(p);
      final Position pr = new Position(centre.row() + deltaC, centre.col() - deltaR);
      rotated.add(pr, data);
    }
    return rotated;
  }

  public SquareGrid<T> flipHorizontal() {
    final SquareGrid<T> rotated = new SquareGrid<>(centre, size);
    for (Map.Entry<Position, T> entry : grid.entrySet()) {
      final Position p = entry.getKey();
      final int deltaR = p.row() - centre.row();
      final T data = get(p);
      final Position pr = new Position(centre.row() - deltaR, p.col());
      rotated.add(pr, data);
    }
    return rotated;
  }

  public SquareGrid<T> flipVertical() {
    final SquareGrid<T> rotated = new SquareGrid<>(centre, size);
    for (Map.Entry<Position, T> entry : grid.entrySet()) {
      final Position p = entry.getKey();
      final int deltaC = p.col() - centre.col();
      final T data = get(p);
      final Position pr = new Position(p.row(), centre.col() - deltaC);
      rotated.add(pr, data);
    }
    return rotated;
  }

  public SquareGrid<T> move(final Position newCentre) {
    final SquareGrid<T> moved = new SquareGrid<>(newCentre, size);
    final Position delta = newCentre.minus(centre);
    grid.forEach((key, value) -> moved.add(key.plus(delta), value));
    return moved;
  }

  public Position findPosition(final T data) {
    return grid.entrySet().stream()
        .filter(entry -> entry.getValue().equals(data))
        .findFirst()
        .map(Map.Entry::getKey)
        .orElse(null);
  }

  public SquareGrid<T> reorient(final Map<T, Position> anchors) {
    final Position otherCentre = findCentre(anchors);
    final Map<T, Position> desiredVectorsFromCentre =
        anchors.entrySet().stream()
            .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().minus(otherCentre)));
    final SquareGrid<T> moved = move(otherCentre).rotate90Clockwise().flipHorizontal();
    final Map<T, Position> currentLocations =
        anchors.keySet().stream().collect(Collectors.toMap(i -> i, moved::findPosition));
    final Map<T, Position> vectorsFromCentre =
        currentLocations.entrySet().stream()
            .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().minus(moved.centre)));

    return moved;
  }

  public Position findCentre(final Map<T, Position> anchors) {
    final Map<T, Position> currentLocations =
        anchors.keySet().stream().collect(Collectors.toMap(i -> i, this::findPosition));
    final Map<T, Position> vectorsFromCentre =
        currentLocations.entrySet().stream()
            .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().minus(centre)));
    final Map<T, Double> hypotenuses =
        vectorsFromCentre.entrySet().stream()
            .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().hypotenuseLength()));

    final List<T> ids = anchors.keySet().stream().toList();
    final T k0 = ids.get(0);
    final T k1 = ids.get(1);
    final T k2 = ids.get(2);

    final GridTrilateration.GridPoint gp0 = anchors.get(k0).toGridPoint();
    final GridTrilateration.GridPoint gp1 = anchors.get(k1).toGridPoint();
    final GridTrilateration.GridPoint gp2 = anchors.get(k2).toGridPoint();

    return GridTrilateration.findCenter(
            gp0, hypotenuses.get(k0), gp1, hypotenuses.get(k1), gp2, hypotenuses.get(k2))
        .toPosition();
  }
}
