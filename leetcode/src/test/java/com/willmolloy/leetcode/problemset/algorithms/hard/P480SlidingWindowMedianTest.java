package com.willmolloy.leetcode.problemset.algorithms.hard;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * P480SlidingWindowMedianTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P480SlidingWindowMedianTest {

  private final P480SlidingWindowMedian fun = new P480SlidingWindowMedian();

  @Test
  void windowOfThree() {
    assertThat(fun.medianSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3))
        .usingExactEquality()
        .containsExactly(1d, -1d, -1d, 3d, 5d, 6d)
        .inOrder();
  }

  @Test
  void windowIsWholeArray() {
    assertThat(fun.medianSlidingWindow(new int[] {1, 4, 2, 3}, 4))
        .usingExactEquality()
        .containsExactly(2.5d);
  }

  @Test
  void windowOfTwoWithZeroes() {
    assertThat(fun.medianSlidingWindow(new int[] {9, 7, 0, 3, 9, 8, 6, 5, 7, 6}, 2))
        .usingExactEquality()
        .containsExactly(8.0, 3.5, 1.5, 6.0, 8.5, 7.0, 5.5, 6.0, 6.5)
        .inOrder();
  }

  @Test
  void integerOverflow() {
    assertThat(fun.medianSlidingWindow(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}, 2))
        .usingExactEquality()
        .containsExactly((double) Integer.MAX_VALUE);
  }
}
