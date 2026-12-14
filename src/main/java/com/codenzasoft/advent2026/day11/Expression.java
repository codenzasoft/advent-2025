package com.codenzasoft.advent2026.day11;

public record Expression(Operand leftOperand, Operand rightOperand, Operator operator) {

  public long evaluateNumber(Accumulator accumulator) {
    return operator.applyNumber(leftOperand, rightOperand, accumulator);
  }

  public boolean evaluateBoolean(Accumulator accumulator) {
    return operator.applyBoolean(leftOperand, rightOperand, accumulator);
  }
}
