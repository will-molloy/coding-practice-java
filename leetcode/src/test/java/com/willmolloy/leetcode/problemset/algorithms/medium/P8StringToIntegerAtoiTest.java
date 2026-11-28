package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P8StringToIntegerAtoiTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P8StringToIntegerAtoiTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P8StringToIntegerAtoi.Java()),
        Arguments.of(new P8StringToIntegerAtoiScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1Positive(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("42")).isEqualTo(42);
    assertThat(function.myAtoi("+42")).isEqualTo(42);
    assertThat(function.myAtoi("+1")).isEqualTo(1);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2NegativeWithWhiteSpace(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("   -42")).isEqualTo(-42);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example3PositiveWithTrailingWords(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("4193 with words")).isEqualTo(4193);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example4InvalidLeadingWords(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("words and 987")).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example5Overflow(P8StringToIntegerAtoi function) {
    //    assertThat(function.myAtoi("-6147483648")).isEqualTo(Integer.MIN_VALUE);
    //    assertThat(function.myAtoi("-91283472332")).isEqualTo(Integer.MIN_VALUE);
    //    assertThat(function.myAtoi("91283472332")).isEqualTo(Integer.MAX_VALUE);
    assertThat(function.myAtoi("20000000000000000000")).isEqualTo(Integer.MAX_VALUE);
    assertThat(function.myAtoi("9876543210")).isEqualTo(Integer.MAX_VALUE);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void decimalPoint(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("3.14159")).isEqualTo(3);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void leadingZeros(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("  0000000000012345678")).isEqualTo(12345678);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void leadingZerosAndPlusSign(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("     +004500")).isEqualTo(4500);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void invalidPlusMinus(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("+-2")).isEqualTo(0);
    assertThat(function.myAtoi("-+1")).isEqualTo(0);
    assertThat(function.myAtoi("+++++1")).isEqualTo(0);
    assertThat(function.myAtoi("--1")).isEqualTo(0);
    assertThat(function.myAtoi("++++-+++--+--123 abc 456")).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void onlySign(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("-")).isEqualTo(0);
    assertThat(function.myAtoi("+")).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void onlyWhiteSpace(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("   ")).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void numbersAfterLettersMustBeIgnored(P8StringToIntegerAtoi function) {
    assertThat(function.myAtoi("  -0012a42")).isEqualTo(-12);
  }
}
