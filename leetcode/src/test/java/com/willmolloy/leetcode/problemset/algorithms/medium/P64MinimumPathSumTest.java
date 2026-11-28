package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P64MinimumPathSumTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P64MinimumPathSumTest {

  static Stream<Arguments> funs() {
    return Stream.of(
        Arguments.of(new P64MinimumPathSum.RecursiveTopDown()),
        Arguments.of(new P64MinimumPathSum.DpBottomUp()),
        Arguments.of(new P64MinimumPathSumScala()));
  }

  @ParameterizedTest
  @MethodSource("funs")
  void example(P64MinimumPathSum fun) {
    assertThat(
            fun.minPathSum(
                new int[][] {
                  {1, 3, 1},
                  {1, 5, 1},
                  {4, 2, 1},
                }))
        .isEqualTo(7);
  }

  @ParameterizedTest
  @MethodSource("funs")
  void largerGrid(P64MinimumPathSum fun) {
    assertThat(
            fun.minPathSum(
                new int[][] {
                  {1, 4, 8, 6, 2, 2, 1, 7},
                  {4, 7, 3, 1, 4, 5, 5, 1},
                  {8, 8, 2, 1, 1, 8, 0, 1},
                  {8, 9, 2, 9, 8, 0, 8, 9},
                  {5, 7, 5, 7, 1, 8, 5, 5},
                  {7, 0, 9, 4, 5, 6, 5, 6},
                  {4, 9, 9, 7, 9, 1, 9, 0},
                }))
        .isEqualTo(47);
  }
}
