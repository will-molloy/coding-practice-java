package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.Arrays;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P18FourSumTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P18FourSumTest {

  static Stream<Arguments> solutions() {
    return Stream.of(Arguments.of(new P18FourSum.Java()), Arguments.of(new P18FourSumScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example(P18FourSum function) {
    assertThat(function.fourSum(new int[] {1, 0, -1, 0, -2, 2}, 0))
        .containsExactly(
            Arrays.asList(-1, 0, 0, 1), Arrays.asList(-2, -1, 1, 2), Arrays.asList(-2, 0, 0, 2));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void mustFilterDuplicateResults(P18FourSum function) {
    assertThat(function.fourSum(new int[] {-3, -2, -1, 0, 0, 1, 2, 3}, 0))
        .containsExactly(
            Arrays.asList(-3, -2, 2, 3),
            Arrays.asList(-3, -1, 1, 3),
            Arrays.asList(-3, 0, 0, 3),
            Arrays.asList(-3, 0, 1, 2),
            Arrays.asList(-2, -1, 0, 3),
            Arrays.asList(-2, -1, 1, 2),
            Arrays.asList(-2, 0, 0, 2),
            Arrays.asList(-1, 0, 0, 1));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void singleSolutionAllZeroes(P18FourSum function) {
    assertThat(function.fourSum(new int[] {0, 0, 0, 0}, 0))
        .containsExactly(Arrays.asList(0, 0, 0, 0));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void moreChancesOfDuplicates(P18FourSum function) {
    assertThat(function.fourSum(new int[] {-1, -5, -5, -3, 2, 5, 0, 4}, -7))
        .containsExactly(Arrays.asList(-5, -5, -1, 4), Arrays.asList(-5, -3, -1, 2));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void withDuplicateValues(P18FourSum function) {
    assertThat(function.fourSum(new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, 4))
        .containsExactly(Arrays.asList(1, 1, 1, 1));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void withDifferentDuplicateValues(P18FourSum function) {
    assertThat(function.fourSum(new int[] {1, 1, 2, 2, 3, 3, -1, -1, -2, -2, -3, -3}, 0))
        .containsExactly(
            Arrays.asList(-3, -3, 3, 3),
            Arrays.asList(-3, -2, 2, 3),
            Arrays.asList(-3, -1, 1, 3),
            Arrays.asList(-3, -1, 2, 2),
            Arrays.asList(-2, -2, 1, 3),
            Arrays.asList(-2, -2, 2, 2),
            Arrays.asList(-2, -1, 1, 2),
            Arrays.asList(-1, -1, 1, 1));
  }
}
