package com.willmolloy.geeksforgeeks.interviews.sortingandsearching;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * ClosestPairSumSortedArrayTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class ClosestPairSumSortedArrayTest {

  @Test
  void simpleArrayLessThanTarget() {
    assertThat(new ClosestPairSumSortedArray().closest(new int[] {10, 22, 28, 29, 30, 40}, 54))
        .isEqualTo(new int[] {22, 30});
  }
}
