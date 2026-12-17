package com.codenzasoft.advent2026.day12;

import com.codenzasoft.advent2024.day6.Position;
import java.util.List;

public record RecursiveRoom(List<String> rows) {

  public char getRoomId(final Position position) {
    final String row = rows.get(position.row());
    return row.charAt(position.col());
  }
}
