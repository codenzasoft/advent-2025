package com.codenzasoft.advent2026.day5;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface Button {

  public static List<Button> parse(String input) {
    final List<Button> types =
        List.of(
            new AppendButton(0),
            new BackspaceButton(),
            new DivideButton(0),
            new MultiplyButton(0),
            new OctalButton(),
            new ReplaceButton(0, 0));
    final String[] labels = input.split(" ");
    final List<Button> buttons = new ArrayList<>();
    for (String label : labels) {
      types.stream()
          .map(type -> type.from(label))
          .filter(Optional::isPresent)
          .map(Optional::get)
          .forEach(buttons::add);
    }
    return buttons;
  }

  Optional<Button> from(String input);

  long apply(long value);
}
