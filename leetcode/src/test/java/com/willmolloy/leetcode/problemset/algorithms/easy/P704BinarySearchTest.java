package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * P704BinarySearchTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P704BinarySearchTest {

  private final P704BinarySearch fun = new P704BinarySearch();

  @Test
  void targetInMiddle() {
    assertThat(fun.search(new int[] {1, 2, 3}, 2)).isEqualTo(1);
  }

  @Test
  void targetInLeft() {
    assertThat(fun.search(new int[] {1, 2, 3}, 1)).isEqualTo(0);
  }

  @Test
  void targetInRight() {
    assertThat(fun.search(new int[] {1, 2, 3}, 3)).isEqualTo(2);
  }

  @Test
  void targetNotFound() {
    assertThat(fun.search(new int[] {1, 2, 3}, 0)).isEqualTo(-1);
  }
}
