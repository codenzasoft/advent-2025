package com.codenzasoft.advent2026.day11;

import java.util.Optional;

public record Instruction(Expression statement, Optional<Expression> condition) {

  public static Instruction parse(String input) {
    final String[] tokens = input.split(" ");
    final Operand left = Operand.parse(tokens[2]);
    final Operator operator = Operator.valueOfSymbol(tokens[3]);
    final Operand right = Operand.parse(tokens[4]);
    final Expression statement = new Expression(left, right, operator);
    if (tokens.length == 5) {
      return new Instruction(statement, Optional.empty());
    }
    final Operand co1 = Operand.parse(tokens[6]);
    final Operand co2 = Operand.parse(tokens[8]);
    final Operator cop = Operator.valueOfSymbol(tokens[7]);
    return new Instruction(statement, Optional.of(new Expression(co1, co2, cop)));
  }

  public Accumulator execute(Accumulator accumulator) {
    boolean evaluate = true;
    if (condition.isPresent()) {
      evaluate = condition.get().evaluateBoolean(accumulator);
    }
    if (evaluate) {
      return new Accumulator(statement.evaluateNumber(accumulator));
    } else {
      return accumulator;
    }
  }
}
