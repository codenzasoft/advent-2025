package com.codenzasoft.advent2026.day7;

public record Vector(String id, int x, int y, String fromId) implements MapInstruction {

  @Override
  public Coordinates findCoordinates(ShovelMap map) {
    final Coordinates from = map.find(fromId);
    final Coordinates resolved = new Coordinates(id, from.x() + x, from.y() + y);
    map.setKnownCoordinates(resolved);
    return resolved;
  }
}
