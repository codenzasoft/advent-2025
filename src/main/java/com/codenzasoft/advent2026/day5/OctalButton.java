package com.codenzasoft.advent2026.day5;

import java.util.Optional;

public record OctalButton() implements Button {

  @Override
  public Optional<Button> from(String input) {
    if (input.equals("[oct]")) {
      return Optional.of(new OctalButton());
    }
    return Optional.empty();
  }

  @Override
  public long apply(long value) {
    final String octal = Long.toOctalString(value);
    return Long.parseLong(octal);
  }
}
