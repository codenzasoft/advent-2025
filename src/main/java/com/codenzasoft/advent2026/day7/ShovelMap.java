package com.codenzasoft.advent2026.day7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ShovelMap {

  final Map<String, List<MapInstruction>> instructions;
  final Map<String, Coordinates> knownCoordinates = new HashMap<>();

  public ShovelMap(List<MapInstruction> instructions) {
    this.instructions = instructions.stream().collect(Collectors.groupingBy(MapInstruction::id));
  }

  public static List<MapInstruction> parse(List<String> input) {
    final List<MapInstruction> result = new ArrayList<>();
    for (String line : input) {
      if (line.contains(" is at ")) {
        final String[] parts = line.split(" ");
        final String id = parts[0];
        final String[] coords = parts[3].split(",");
        result.add(new Coordinates(id, Integer.parseInt(coords[0]), Integer.parseInt(coords[1])));
      } else if (line.contains(" from ")) {
        final String[] parts = line.split(" ");
        final String id = parts[0];
        final String fromId = parts[4];
        final String[] coords = parts[2].split(",");
        result.add(
            new Vector(id, Integer.parseInt(coords[0]), Integer.parseInt(coords[1]), fromId));
      } else if (line.contains(" is between ")) {
        final String[] parts = line.split(" ");
        final String id = parts[0];
        final String id1 = parts[3];
        final String id2 = parts[5];
        result.add(new Between(id, id1, id2));
      }
    }
    return result;
  }

  public void setKnownCoordinates(Coordinates coordinates) {
    knownCoordinates.put(coordinates.id(), coordinates);
  }

  public Coordinates find(final String locationId) {
    final Coordinates known = knownCoordinates.get(locationId);
    if (known != null) {
      return known;
    }
    final List<MapInstruction> instruction = instructions.getOrDefault(locationId, List.of());
    if (instruction.isEmpty()) {
      System.out.println("Unknown location " + locationId);
      return null;
    }
    return instruction.getFirst().findCoordinates(this);
  }
}
