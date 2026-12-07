package com.codenzasoft.advent2026.day7;

public interface MapInstruction {

  String id();

  boolean isOperand(String id);

  Coordinates findCoordinates(ShovelMap map);

  Coordinates findOperandCoordinates(ShovelMap map, String operandId);

  MapInstruction replaceId(String from, String to);

  Object destinationKey();
}
