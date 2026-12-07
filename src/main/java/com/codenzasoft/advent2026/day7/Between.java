package com.codenzasoft.advent2026.day7;

public record Between(String id, String id1, String id2) implements MapInstruction {

  @Override
  public Coordinates findCoordinates(ShovelMap map) {
    final Coordinates c1 = map.find(id1);
    final Coordinates c2 = map.find(id2);
    final int deltaX = (c2.x() - c1.x()) / 2;
    final int deltaY = (c2.y() - c1.y()) / 2;
    final Coordinates resolved = new Coordinates(id, c1.x() + deltaX, c1.y() + deltaY);
    map.setKnownCoordinates(resolved);
    return resolved;
  }
}
