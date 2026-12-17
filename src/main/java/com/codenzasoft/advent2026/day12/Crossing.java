package com.codenzasoft.advent2026.day12;

import java.util.List;

public record Crossing(Side from, Side to) {

  /** The six ways to cross enter and exit (cross) a square with a door on each side. */
  public static final List<Crossing> CROSSINGS =
      List.of(
          new Crossing(Side.LEFT, Side.RIGHT),
          new Crossing(Side.LEFT, Side.TOP),
          new Crossing(Side.LEFT, Side.BOTTOM),
          new Crossing(Side.TOP, Side.BOTTOM),
          new Crossing(Side.TOP, Side.RIGHT),
          new Crossing(Side.BOTTOM, Side.RIGHT));
}
