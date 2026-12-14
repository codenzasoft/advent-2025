package com.codenzasoft.advent2026.day11;

public class AccumulatorOperand extends Operand {

  @Override
  public long getValue(Accumulator accumulator) {
    return accumulator.value();
  }
}
