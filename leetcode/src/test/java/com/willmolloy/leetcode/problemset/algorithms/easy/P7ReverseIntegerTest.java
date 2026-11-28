package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P7ReverseIntegerTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P7ReverseIntegerTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P7ReverseInteger.Java()), Arguments.of(new P7ReverseIntegerScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1Positive(P7ReverseInteger function) {
    assertThat(function.reverse(123)).isEqualTo(321);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2Negative(P7ReverseInteger function) {
    assertThat(function.reverse(-123)).isEqualTo(-321);
    assertThat(function.reverse(-2001)).isEqualTo(-1002);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example3LeadingZero(P7ReverseInteger function) {
    assertThat(function.reverse(120)).isEqualTo(21);
    assertThat(function.reverse(900)).isEqualTo(9);
    assertThat(function.reverse(2_000_000_000)).isEqualTo(2);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void zero(P7ReverseInteger function) {
    assertThat(function.reverse(0)).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void palindromes(P7ReverseInteger function) {
    assertThat(function.reverse(1001)).isEqualTo(1001);
    assertThat(function.reverse(-1)).isEqualTo(-1);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void overflow(P7ReverseInteger function) {
    assertThat(function.reverse(Integer.MAX_VALUE)).isEqualTo(0);
    assertThat(function.reverse(Integer.MIN_VALUE)).isEqualTo(0);
    assertThat(function.reverse(1_000_000_003)).isEqualTo(0);
  }
}
