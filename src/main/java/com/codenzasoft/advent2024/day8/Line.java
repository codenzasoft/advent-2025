package com.codenzasoft.advent2024.day8;

import java.util.ArrayList;
import java.util.List;

public record Line(Coordinates from, Coordinates to) {

  public Coordinates getDifference() {
    return to.subtract(from);
  }

  public Line getAntinodes() {
    final Coordinates difference = getDifference();
    return new Line(from.subtract(difference), to.add(difference));
  }

  public List<Coordinates> getExtendedPointsWithin(final CityMap map) {
    final Coordinates increment = getDifference();
    //    final Coordinates increment = difference.getLowestCommonFactor();
    final List<Coordinates> result = new ArrayList<>();
    Coordinates position = from();
    while (map.contains(position)) {
      result.add(position);
      position = position.add(increment);
    }
    position = from().subtract(increment);
    while (map.contains(position)) {
      result.add(position);
      position = position.subtract(increment);
    }
    return result;
  }
}
