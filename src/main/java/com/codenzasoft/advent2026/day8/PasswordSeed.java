package com.codenzasoft.advent2026.day8;

public record PasswordSeed(String seed) {

  public PasswordSeed extend(int n) {
    int startIndex = n - 1;
    int endIndex = startIndex + n;
    final String subString = seed.substring(startIndex, endIndex);
    return new PasswordSeed(seed + new StringBuilder().append(subString).reverse());
  }
}
