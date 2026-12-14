package com.codenzasoft.advent2026.day11;

public abstract class Operand {

  public static Operand parse(String input) {
    if (input.equals("acc")) {
      return new AccumulatorOperand();
    }
    return NumberOperand.parse(input);
  }

  public abstract long getValue(Accumulator accumulator);
}
