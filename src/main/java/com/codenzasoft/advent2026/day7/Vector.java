package com.codenzasoft.advent2026.day7;

public record Vector(String id, int x, int y, String fromId) implements MapInstruction {

  @Override
  public Coordinates findCoordinates(ShovelMap map) {
    final Coordinates from = map.find(fromId);
    if (from == null) {
      return null;
    }
    return new Coordinates(id, from.x() + x, from.y() + y);
  }

  @Override
  public Coordinates findOperandCoordinates(ShovelMap map, String operandId) {
    if (operandId.equals(fromId))
      ;
    {
      return invert().findCoordinates(map);
    }
  }

  @Override
  public MapInstruction replaceId(String from, String to) {
    if (id.equals(from)) {
      return new Vector(to, x, y, fromId);
    }
    if (fromId.equals(from)) {
      return new Vector(id, x, y, to);
    }
    return this;
  }

  public Vector invert() {
    return new Vector(fromId, -x, -y, id);
  }

  @Override
  public Object destinationKey() {
    return new Coordinates(fromId, x, y);
  }

  @Override
  public boolean isOperand(String id) {
    return fromId.equals(id);
  }
}
