package com.codenzasoft.advent2026.day12;

import java.util.ArrayList;
import java.util.List;

public record Room(char id, RecursiveRoom recursiveRoom, MundaneRoom mundaneRoom) {

  public static List<Room> parse(List<String> lines) {
    List<Room> rooms = new ArrayList<>();
    int lineIndex = 0;
    while (lineIndex < lines.size()) {
      String line = lines.get(lineIndex);
      if (line.startsWith("Room")) {
        final char id = line.charAt(line.length() - 3);
        lineIndex = lineIndex + 2;
        final List<String> recursiveLines = new ArrayList<>();
        while (!lines.get(lineIndex).trim().isEmpty()) {
          recursiveLines.add(lines.get(lineIndex));
          lineIndex++;
        }
        final List<String> mundaneLines = new ArrayList<>();
        lineIndex++;
        while (lineIndex < lines.size() && !lines.get(lineIndex).trim().isEmpty()) {
          mundaneLines.add(lines.get(lineIndex));
          lineIndex++;
        }
        rooms.add(new Room(id, new RecursiveRoom(recursiveLines), MundaneRoom.parse(mundaneLines)));
      }
      lineIndex++;
    }
    return rooms;
  }
}
