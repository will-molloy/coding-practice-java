package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.Arrays;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P15ThreeSumTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P15ThreeSumTest {

  static Stream<Arguments> solutions() {
    return Stream.of(Arguments.of(new P15ThreeSum.Java()), Arguments.of(new P15ThreeSumScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example(P15ThreeSum function) {
    assertThat(function.threeSum(new int[] {-1, 0, 1, 2, -1, -4}))
        .containsExactly(Arrays.asList(-1, 0, 1), Arrays.asList(-1, -1, 2));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void duplicatesZeroes(P15ThreeSum function) {
    assertThat(function.threeSum(new int[] {1, 0, 0, 0, 3, 4, -2}))
        .containsExactly(Arrays.asList(0, 0, 0));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void findsAllValueSetsWhichSumToZero(P15ThreeSum function) {
    assertThat(function.threeSum(new int[] {-1, 0, 1, 2, 4, 4}))
        .containsExactly(Arrays.asList(-1, 0, 1));
    assertThat(function.threeSum(new int[] {-1, 0, 1, 2, 4, -4}))
        .containsExactly(Arrays.asList(-4, 0, 4), Arrays.asList(-1, 0, 1));
  }
}
