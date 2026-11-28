package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P29DivideTwoIntegersTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P29DivideTwoIntegersTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P29DivideTwoIntegers.Java()),
        Arguments.of(new P29DivideTwoIntegersScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(P29DivideTwoIntegers fun) {
    assertThat(fun.divide(10, 3)).isEqualTo(3);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(P29DivideTwoIntegers fun) {
    assertThat(fun.divide(7, -3)).isEqualTo(-2);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void bothNegative(P29DivideTwoIntegers fun) {
    assertThat(fun.divide(-8, -2)).isEqualTo(4);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void overflow(P29DivideTwoIntegers fun) {
    assertThat(fun.divide(Integer.MIN_VALUE, -1)).isEqualTo(Integer.MAX_VALUE);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void maxValue(P29DivideTwoIntegers fun) {
    assertThat(fun.divide(Integer.MAX_VALUE, -1)).isEqualTo(-Integer.MAX_VALUE);
  }
}
