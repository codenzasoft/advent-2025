package com.codenzasoft.advent2026.day7;

import org.apache.commons.math3.util.Pair;

public record Coordinates(String id, int x, int y) implements MapInstruction {
  @Override
  public Coordinates findCoordinates(ShovelMap map) {
    return this;
  }

  @Override
  public Coordinates findOperandCoordinates(ShovelMap map, String operandId) {
    return null;
  }

  @Override
  public MapInstruction replaceId(String from, String to) {
    if (id.equals(from)) {
      return new Coordinates(to, x, y);
    }
    return this;
  }

  @Override
  public Object destinationKey() {
    return Pair.create(x, y);
  }

  @Override
  public boolean isOperand(String id) {
    return false;
  }
}
