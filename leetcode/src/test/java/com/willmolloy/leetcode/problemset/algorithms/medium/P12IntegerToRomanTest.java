package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P12IntegerToRomanTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P12IntegerToRomanTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P12IntegerToRoman.Java()), Arguments.of(new P12IntegerToRomanScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(P12IntegerToRoman function) {
    assertThat(function.intToRoman(3)).isEqualTo("III");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(P12IntegerToRoman function) {
    assertThat(function.intToRoman(4)).isEqualTo("IV");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example3(P12IntegerToRoman function) {
    assertThat(function.intToRoman(9)).isEqualTo("IX");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example4(P12IntegerToRoman function) {
    assertThat(function.intToRoman(58)).isEqualTo("LVIII");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example5(P12IntegerToRoman function) {
    assertThat(function.intToRoman(1994)).isEqualTo("MCMXCIV");
  }
}
