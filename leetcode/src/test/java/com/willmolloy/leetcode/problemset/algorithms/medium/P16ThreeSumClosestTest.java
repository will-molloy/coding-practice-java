package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P16ThreeSumClosestTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P16ThreeSumClosestTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P16ThreeSumClosest.Java()), Arguments.of(new P16ThreeSumClosestScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example(P16ThreeSumClosest function) {
    assertThat(function.threeSumClosest(new int[] {-1, 2, 1, -4}, 1)).isEqualTo(2);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void canSumToTarget(P16ThreeSumClosest function) {
    assertThat(function.threeSumClosest(new int[] {-1, 2, 1, -4}, 2)).isEqualTo(2);
    assertThat(function.threeSumClosest(new int[] {1, 1, -1, -1, 3}, -1)).isEqualTo(-1);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void equalElements(P16ThreeSumClosest function) {
    assertThat(function.threeSumClosest(new int[] {0, 0, 0, 0, 0}, 20)).isEqualTo(0);
    assertThat(function.threeSumClosest(new int[] {1, 1, 1, 1}, 3)).isEqualTo(3);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void exactlyThreeElements(P16ThreeSumClosest function) {
    assertThat(function.threeSumClosest(new int[] {0, 1, 2}, 0)).isEqualTo(3);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void targetOutOfReach(P16ThreeSumClosest function) {
    assertThat(function.threeSumClosest(new int[] {-1, 0, 1, 1, 55}, 3)).isEqualTo(2);
    assertThat(function.threeSumClosest(new int[] {1, 1, 1, 0}, -100)).isEqualTo(2);
  }
}
