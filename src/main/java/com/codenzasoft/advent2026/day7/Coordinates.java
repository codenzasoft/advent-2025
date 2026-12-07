package com.codenzasoft.advent2026.day7;

public record Coordinates(String id, int x, int y) implements MapInstruction {
  @Override
  public Coordinates findCoordinates(ShovelMap map) {
    map.setKnownCoordinates(this);
    return this;
  }
}
