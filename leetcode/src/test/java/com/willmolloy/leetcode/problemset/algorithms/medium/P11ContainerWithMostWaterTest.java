package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P11ContainerWithMostWaterTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P11ContainerWithMostWaterTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P11ContainerWithMostWater.Java()),
        Arguments.of(new P11ContainerWithMostWaterScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example(P11ContainerWithMostWater function) {
    assertThat(function.maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7})).isEqualTo(49);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void twoEqualHeights(P11ContainerWithMostWater function) {
    assertThat(function.maxArea(new int[] {1, 1})).isEqualTo(1);
  }
}
