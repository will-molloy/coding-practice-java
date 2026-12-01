package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P53MaximumSubarrayTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P53MaximumSubarrayTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P53MaximumSubarray.Java()), Arguments.of(new P53MaximumSubarrayScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example(P53MaximumSubarray solution) {
    assertThat(solution.maxSubArray(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4})).isEqualTo(6);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void allNegatives(P53MaximumSubarray solution) {
    assertThat(solution.maxSubArray(new int[] {-2, -3, -1, -5})).isEqualTo(-1);
    assertThat(solution.maxSubArray(new int[] {-2, -1})).isEqualTo(-1);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void zeroSum(P53MaximumSubarray solution) {
    assertThat(solution.maxSubArray(new int[] {-3, -1, 0})).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void empty(P53MaximumSubarray solution) {
    assertThat(solution.maxSubArray(new int[] {})).isEqualTo(0);
  }
}
