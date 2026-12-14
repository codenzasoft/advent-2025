package com.codenzasoft.advent2026.day11;

public enum Operator {
  PLUS('+'),
  MINUS('-'),
  LESS_THAN('<'),
  GREATER_THAN('>'),
  ;

  private char symbol;

  private Operator(char symbol) {
    this.symbol = symbol;
  }

  public static Operator valueOfSymbol(String symbol) {
    for (Operator operator : Operator.values()) {
      if (operator.symbol == symbol.charAt(0)) {
        return operator;
      }
    }
    return null;
  }

  public long applyNumber(final Operand left, final Operand right, final Accumulator accumulator) {
    return switch (this) {
      case PLUS -> left.getValue(accumulator) + right.getValue(accumulator);
      case MINUS -> left.getValue(accumulator) - right.getValue(accumulator);
      default -> throw new IllegalArgumentException("illegal operator " + symbol);
    };
  }

  public boolean applyBoolean(
      final Operand left, final Operand right, final Accumulator accumulator) {
    return switch (this) {
      case LESS_THAN -> left.getValue(accumulator) < right.getValue(accumulator);
      case GREATER_THAN -> left.getValue(accumulator) > right.getValue(accumulator);
      default -> throw new IllegalArgumentException("illegal operator " + symbol);
    };
  }
}
