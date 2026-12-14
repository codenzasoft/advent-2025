package com.codenzasoft.advent2026.day11;

public class NumberOperand extends Operand {

  private final long value;

  public static NumberOperand parse(String input) {
    return new NumberOperand(Long.parseLong(input));
  }

  public NumberOperand(long value) {
    this.value = value;
  }

  public long getValue(final Accumulator accumulator) {
    return value;
  }
}
