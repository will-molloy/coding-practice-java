package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * P217ContainsDuplicateTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P217ContainsDuplicateTest {

  private final P217ContainsDuplicate fun = new P217ContainsDuplicate();

  @Test
  void noDuplicate() {
    assertThat(fun.containsDuplicate(new int[] {1, 2})).isFalse();
  }

  @Test
  void duplicate() {
    assertThat(fun.containsDuplicate(new int[] {1, 1})).isTrue();
  }
}
