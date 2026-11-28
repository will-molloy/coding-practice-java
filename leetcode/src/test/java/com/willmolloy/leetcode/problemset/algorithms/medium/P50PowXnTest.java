package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;
import static com.willmolloy.testlib.CartesianProduct.cartesianProduct;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P50PowXnTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P50PowXnTest {

  @ParameterizedTest
  @MethodSource
  void examples(P50PowXn fun, double x, int n, double expected) {
    assertThat(fun.myPow(x, n)).isWithin(0.1).of(expected);
  }

  static Stream<Arguments> examples() {
    return cartesianProduct(
        Stream.of(
            new P50PowXn.LinearRecursive(), new P50PowXn.Log2Recursive(), new P50PowXnScala()),
        Stream.of(
            Arguments.of(2, 10, 1024),
            Arguments.of(2.1, 3, 9.261),
            Arguments.of(2, -2, 0.25),
            Arguments.of(10, 2, 100),
            Arguments.of(7, 3, 343),
            Arguments.of(-2, 3, -8),
            Arguments.of(-20, 4, 160000),
            Arguments.of(10, 0, 1),
            Arguments.of(-2, 0, 1),
            Arguments.of(34.00515, -3, 0.00003)));
  }

  @ParameterizedTest
  @MethodSource
  void largeExponents(P50PowXn fun, double x, int n, double expected) {
    assertThat(fun.myPow(x, n)).isWithin(0.1).of(expected);
  }

  static Stream<Arguments> largeExponents() {
    return cartesianProduct(
        Stream.of(new P50PowXn.Log2Recursive(), new P50PowXnScala()),
        Stream.of(Arguments.of(1, Integer.MAX_VALUE, 1), Arguments.of(1, Integer.MIN_VALUE, 1)));
  }
}
