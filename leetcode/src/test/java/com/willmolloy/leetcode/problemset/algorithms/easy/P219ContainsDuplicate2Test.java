package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * P219ContainsDuplicate2Test.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P219ContainsDuplicate2Test {

  private final P219ContainsDuplicate2 fun = new P219ContainsDuplicate2();

  @Test
  void duplicateJustInRange() {
    assertThat(fun.containsNearbyDuplicate(new int[] {1, 2, 3, 1}, 3)).isTrue();
  }

  @Test
  void noDuplicates() {
    assertThat(fun.containsNearbyDuplicate(new int[] {1, 2, 3, 4}, 3)).isFalse();
  }

  @Test
  void sameElementsButZeroDistance() {
    assertThat(fun.containsNearbyDuplicate(new int[] {1, 1, 1, 1}, 0)).isFalse();
  }
}
