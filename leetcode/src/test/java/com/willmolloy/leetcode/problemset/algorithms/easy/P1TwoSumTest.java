package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P1TwoSumTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P1TwoSumTest {

  private static final int[] EMPTY = {};

  static Stream<Arguments> solutions() {
    return Stream.of(Arguments.of(new P1TwoSum.Java()), Arguments.of(new P1TwoSumScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void hasSolutions(P1TwoSum function) {
    assertThat(function.solve(new int[] {2, 7, 11, 15}, 9)).isEqualTo(new int[] {0, 1});
    assertThat(function.solve(new int[] {1, 2, 3, 4, 5, 6}, 7)).isEqualTo(new int[] {2, 3});
    assertThat(function.solve(new int[] {3, 2, 1, 0, -1, -2, -3}, -5)).isEqualTo(new int[] {5, 6});
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void hasNoSolution(P1TwoSum function) {
    assertThat(function.solve(new int[] {1, 2, 3, 4, 5, 6}, 80)).isEqualTo(EMPTY);
  }
}
