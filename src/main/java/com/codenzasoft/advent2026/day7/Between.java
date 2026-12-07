package com.codenzasoft.advent2026.day7;

import java.util.List;
import java.util.Set;

public record Between(String id, String id1, String id2) implements MapInstruction {

  @Override
  public Coordinates findCoordinates(ShovelMap map) {
    final Coordinates c1 = map.find(id1);
    final Coordinates c2 = map.find(id2);
    if (c1 == null || c2 == null) {
      List<MapInstruction> equivalent =
          map.getInstructions().stream()
              .filter(i -> i.destinationKey().equals(destinationKey()))
              .filter(i -> !i.equals(this))
              .toList();
      for (MapInstruction instruction : equivalent) {
        final Coordinates c = map.find(instruction.id());
        if (c != null) {
          return c;
        }
      }
      return null;
    }
    final int deltaX = (c2.x() - c1.x()) / 2;
    final int deltaY = (c2.y() - c1.y()) / 2;
    return new Coordinates(id, c1.x() + deltaX, c1.y() + deltaY);
  }

  @Override
  public Coordinates findOperandCoordinates(ShovelMap map, String operandId) {
    if (id1.equals(operandId)) {
      final Coordinates idCoordinates = map.find(id);
      final Coordinates i2Coordinates = map.find(id2);
      if (idCoordinates != null && i2Coordinates != null) {
        final int deltaX = idCoordinates.x() - i2Coordinates.x();
        final int deltaY = idCoordinates.y() - i2Coordinates.y();
        return new Coordinates(operandId, idCoordinates.x() + deltaX, idCoordinates.y() + deltaY);
      }
    } else if (id2.equals(operandId)) {
      final Coordinates idCoordinates = map.find(id);
      final Coordinates i1Coordinates = map.find(id1);
      if (idCoordinates != null && i1Coordinates != null) {
        final int deltaX = idCoordinates.x() - i1Coordinates.x();
        final int deltaY = idCoordinates.y() - i1Coordinates.y();
        return new Coordinates(operandId, idCoordinates.x() + deltaX, idCoordinates.y() + deltaY);
      }
    }
    return null;
  }

  @Override
  public Object destinationKey() {
    return Set.of(id1, id2);
  }

  @Override
  public Between replaceId(String from, String to) {
    if (id.equals(from)) {
      return new Between(to, id1, id2);
    }
    if (id1.equals(to)) {
      return new Between(id, to, id2);
    }
    if (id2.equals(to)) {
      return new Between(id, id1, to);
    }
    return this;
  }

  @Override
  public boolean isOperand(String id) {
    return id1.equals(id) || id2.equals(id);
  }
}
