package com.codenzasoft.advent2026.day5;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record AppendButton(long digit) implements Button {

  @Override
  public Optional<Button> from(String input) {
    final Pattern pattern = Pattern.compile("\\[(\\d+)]");
    final Matcher matcher = pattern.matcher(input);
    if (matcher.find()) {
      return Optional.of(new AppendButton(Integer.parseInt(matcher.group(1))));
    }
    return Optional.empty();
  }

  @Override
  public long apply(long value) {
    final StringBuilder builder = new StringBuilder();
    builder.append(value).append(digit);
    return Long.parseLong(builder.toString());
  }
}
