package com.codenzasoft.advent2026.day8;

import java.util.List;

public record PasswordSpecification(String seed, int start, int length) {

  public static PasswordSpecification parse(List<String> input) {
    final String[] seedParts = input.getFirst().split(":");
    final String[] startParts = input.get(1).split(":");
    final String[] lengthParts = input.get(2).split(":");
    final String seed = seedParts[1].trim();
    final int start = Integer.parseInt(startParts[1].trim());
    final int length = Integer.parseInt(lengthParts[1].trim());
    return new PasswordSpecification(seed, start, length);
  }

  public String generatePassword() {
    PasswordSeed seed = new PasswordSeed(seed());
    final int requiredLength = start() + length();
    int pass = 0;
    while (seed.seed().length() < requiredLength) {
      pass++;
      seed = seed.extend(pass);
    }
    return seed.seed().substring(start - 1, start + length - 1);
  }
}
