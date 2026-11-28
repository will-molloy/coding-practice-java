package com.willmolloy.leetcode.problemset.algorithms.hard;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * P847ShortestPathVisitingAllNodesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P847ShortestPathVisitingAllNodesTest {

  private final P847ShortestPathVisitingAllNodes fun = new P847ShortestPathVisitingAllNodes();

  @Test
  void notAllConnected() {
    assertThat(fun.shortestPathLength(new int[][] {{1, 2, 3}, {0}, {0}, {0}})).isEqualTo(4);
  }

  @Test
  void allConnected() {
    assertThat(
            fun.shortestPathLength(
                new int[][] {{0, 1, 2, 3}, {0, 1, 2, 3}, {0, 1, 2, 3}, {0, 1, 2, 3}}))
        .isEqualTo(3);
  }
}
