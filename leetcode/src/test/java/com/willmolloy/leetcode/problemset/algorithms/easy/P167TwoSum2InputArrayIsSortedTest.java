package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * P167TwoSum2InputArrayIsSortedTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P167TwoSum2InputArrayIsSortedTest {

  private final P167TwoSum2InputArrayIsSorted fun = new P167TwoSum2InputArrayIsSorted();

  @Test
  void example() {
    assertThat(fun.twoSum(new int[] {2, 7, 11, 15}, 9)).asList().containsExactly(1, 2).inOrder();
  }

  @Test
  void noSolution() {
    assertThat(fun.twoSum(new int[] {2, 7, 11, 15}, 0)).isEmpty();
  }
}
