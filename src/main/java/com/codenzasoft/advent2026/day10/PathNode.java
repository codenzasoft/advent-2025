package com.codenzasoft.advent2026.day10;

import com.codenzasoft.advent2024.day6.Position;
import java.util.ArrayList;
import java.util.List;

public class PathNode {

  private List<PathNode> children = new ArrayList<>();
  private final Position position;

  public PathNode(Position position) {
    this.position = position;
  }

  public Position getPosition() {
    return position;
  }

  public void addChild(final PathNode node) {
    children.add(node);
  }
}
