package com.willmolloy.geeksforgeeks.problems.medium;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * FindNumberOfIslandsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class FindNumberOfIslandsTest {

  @Test
  void twoIslands() {
    assertThat(FindNumberOfIslands.findIsland(new int[][] {{1, 1, 0}, {0, 0, 1}, {1, 0, 1}}, 3, 3))
        .isEqualTo(2);
  }
}
