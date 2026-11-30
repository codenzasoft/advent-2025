package com.codenzasoft.advent2024.day16;

public record Node(Trajectory trajectory, long cost) implements Comparable<Node> {

  @Override
  public int compareTo(Node o) {
    return Long.compare(this.cost, o.cost);
  }
}
