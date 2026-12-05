package com.codenzasoft.advent2026.day5;

import java.util.Optional;

public record BackspaceButton() implements Button {

  @Override
  public Optional<Button> from(String input) {
    if (input.equals("[bksp]")) {
      return Optional.of(new BackspaceButton());
    }
    return Optional.empty();
  }

  @Override
  public long apply(long value) {
    return value / 10;
  }
}
