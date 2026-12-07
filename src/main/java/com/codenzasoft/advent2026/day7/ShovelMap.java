package com.codenzasoft.advent2026.day7;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ShovelMap {

  Map<String, List<MapInstruction>> instructions;
  final Map<String, Coordinates> knownCoordinates = new HashMap<>();
  final Set<String> searching = new HashSet<>();

  public ShovelMap(List<MapInstruction> instructions) {
    this.instructions = instructions.stream().collect(Collectors.groupingBy(MapInstruction::id));
  }

  public List<MapInstruction> getInstructions() {
    return instructions.values().stream().flatMap(List::stream).collect(Collectors.toList());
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

  public static List<MapInstruction> flatten(final List<MapInstruction> input) {
    final Map<Object, List<MapInstruction>> maybeDups =
        input.stream().collect(Collectors.groupingBy(MapInstruction::destinationKey));
    final Map<Object, List<MapInstruction>> dups =
        maybeDups.entrySet().stream()
            .filter(entry -> entry.getValue().size() > 1)
            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    final int[] sizes = dups.values().stream().mapToInt(Collection::size).distinct().toArray();
    if (sizes.length != 1 && sizes[0] != 2) {
      throw new IllegalStateException("unexpected");
    }
    final Map<String, String> equivalent =
        dups.values().stream()
            .collect(Collectors.toMap(pair -> pair.getFirst().id(), pair -> pair.getLast().id()));
    Set<MapInstruction> flattened = new HashSet<>(input);
    for (Map.Entry<String, String> entry : equivalent.entrySet()) {
      final String key = entry.getKey();
      final String equivalentKey = entry.getValue();
      flattened =
          flattened.stream().map(i -> i.replaceId(key, equivalentKey)).collect(Collectors.toSet());
    }
    return flattened.stream().toList();
  }

  // may not be prudent
  public static List<MapInstruction> flattenKnownCoordinates(final List<MapInstruction> input) {
    final Map<String, Coordinates> knownCoordinates =
        input.stream()
            .filter(i -> i instanceof Coordinates)
            .map(i -> (Coordinates) i)
            .collect(Collectors.toMap(Coordinates::id, i -> i));
    final List<MapInstruction> unknownCoordinates =
        input.stream().filter(i -> !knownCoordinates.containsKey(i.id())).toList();
    return Stream.concat(knownCoordinates.values().stream(), unknownCoordinates.stream()).toList();
  }

  public void setKnownCoordinates(Coordinates coordinates) {
    knownCoordinates.put(coordinates.id(), coordinates);
    System.out.println("Known coordinates for: " + coordinates.id());
  }

  public Coordinates find(final String locationId) {
    final Coordinates known = knownCoordinates.get(locationId);
    if (known != null) {
      return known;
    }
    if (searching.contains(locationId)) {
      // cycle
      System.out.println("Cycle searching for: " + locationId);
      return null;
    }
    try {
      searching.add(locationId);
      List<MapInstruction> list = instructions.getOrDefault(locationId, List.of());
      if (list.isEmpty()) {
        System.out.println("Unknown location " + locationId);
        final List<MapInstruction> operandList =
            instructions.values().stream()
                .flatMap(Collection::stream)
                .filter(i -> i.isOperand(locationId))
                .toList();
        for (MapInstruction instruction : operandList) {
          final Coordinates coordinates = instruction.findOperandCoordinates(this, locationId);
          if (coordinates != null) {
            setKnownCoordinates(coordinates);
            return coordinates;
          }
        }
      } else {
        for (final MapInstruction instruction : list) {
          final Coordinates coordinates = instruction.findCoordinates(this);
          if (coordinates != null) {
            setKnownCoordinates(coordinates);
            return coordinates;
          }
        }
      }
      return null;
    } finally {
      searching.remove(locationId);
    }
  }

  private void removeInstruction(final MapInstruction instruction) {
    final List<MapInstruction> updated =
        instructions.values().stream()
            .flatMap(Collection::stream)
            .filter(i -> !i.equals(instruction))
            .toList();
    this.instructions = updated.stream().collect(Collectors.groupingBy(MapInstruction::id));
  }

  private void addInstruction(final MapInstruction instruction) {
    this.instructions =
        Stream.concat(
                instructions.values().stream().flatMap(Collection::stream), Stream.of(instruction))
            .collect(Collectors.groupingBy(MapInstruction::id));
  }
}
