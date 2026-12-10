package com.codenzasoft.advent2026.day9;

import com.codenzasoft.advent2024.day6.Position;
import java.util.Set;

public class BoardAnalyzer {

  public static MainBoard analyze(final MainBoard board) {
    MainBoard result = board;
    int knownTraces;
    do {
      knownTraces = result.traces().size();
      result = addKnownTraces(result);
    } while (result.traces().size() > knownTraces);
    return result;
  }

  public static MainBoard addKnownTraces(final MainBoard board) {
    MainBoard result = board;
    for (int row = 0; row < board.rows(); row++) {
      for (int col = 0; col < board.columns(); col++) {
        final Position position = new Position(row, col);
        if (result.isEmpty(position)) {
          final Set<Connection> fixed = result.getFixedConnections(position);
          if (fixed.size() == 2) {
            result = result.addTrace(Trace.fromConnections(fixed), position);
          } else {
            final Set<Connection> open = result.getOpenConnections(position);
            final Trace trace = Trace.getTraceFor(open);
            if (trace != null) {
              result = result.addTrace(trace, position);
            }
          }
        }
      }
    }
    return result;
  }
}
