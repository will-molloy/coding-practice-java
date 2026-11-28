package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P46PermutationsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P46PermutationsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P46Permutations.Java()), Arguments.of(new P46PermutationsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example(P46Permutations fun) {
    assertThat(fun.permute(new int[] {1, 2, 3}))
        .containsExactly(
            List.of(1, 2, 3),
            List.of(1, 3, 2),
            List.of(2, 1, 3),
            List.of(2, 3, 1),
            List.of(3, 1, 2),
            List.of(3, 2, 1));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void oneElement(P46Permutations fun) {
    assertThat(fun.permute(new int[] {1})).containsExactly(List.of(1));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void twoElements(P46Permutations fun) {
    assertThat(fun.permute(new int[] {1, 2})).containsExactly(List.of(1, 2), List.of(2, 1));
  }
}
