package com.codenzasoft.advent2026.day5;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record ReplaceButton(int original, int replacement) implements Button {

  @Override
  public Optional<Button> from(String input) {
    final Pattern pattern = Pattern.compile("\\[(\\d+)->(\\d+)]");
    final Matcher matcher = pattern.matcher(input);
    if (matcher.find()) {
      return Optional.of(
          new ReplaceButton(
              Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2))));
    }
    return Optional.empty();
  }

  @Override
  public long apply(long value) {
    final String digits = Long.toString(value);
    final String from = Long.toString(original);
    final String to = Long.toString(replacement);
    final String result = digits.replaceAll(from, to);
    return Long.parseLong(result);
  }
}
