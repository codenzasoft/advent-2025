package com.codenzasoft.advent2026.day5;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record DivideButton(long divisor) implements Button {

  @Override
  public Optional<Button> from(String input) {
    final Pattern pattern = Pattern.compile("\\[/(\\d+)]");
    final Matcher matcher = pattern.matcher(input);
    if (matcher.find()) {
      return Optional.of(new DivideButton(Long.parseLong(matcher.group(1))));
    }
    return Optional.empty();
  }

  @Override
  public long apply(long value) {
    return value / divisor;
  }
}
