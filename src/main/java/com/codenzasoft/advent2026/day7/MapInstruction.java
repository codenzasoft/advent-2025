package com.codenzasoft.advent2026.day7;

public interface MapInstruction {

  String id();

  Coordinates findCoordinates(ShovelMap map);
}
