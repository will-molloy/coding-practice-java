package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * P703KthLargestElementInAStreamTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P703KthLargestElementInAStreamTest {

  @Test
  void initialSizeEqualToK() {
    P703KthLargestElementInAStream stream = new P703KthLargestElementInAStream(1, new int[] {1});
    assertThat(stream.add(3)).isEqualTo(3);
    assertThat(stream.add(80)).isEqualTo(80);
    assertThat(stream.add(70)).isEqualTo(80);
  }

  @Test
  void initialSizeLargerThanK() {
    P703KthLargestElementInAStream stream = new P703KthLargestElementInAStream(1, new int[] {1, 2});
    assertThat(stream.add(3)).isEqualTo(3);
    assertThat(stream.add(80)).isEqualTo(80);
    assertThat(stream.add(70)).isEqualTo(80);
  }

  @Test
  void initialSizeSmallerThanK() {
    P703KthLargestElementInAStream stream = new P703KthLargestElementInAStream(2, new int[] {1});
    assertThat(stream.add(3)).isEqualTo(1);
    assertThat(stream.add(80)).isEqualTo(3);
    assertThat(stream.add(70)).isEqualTo(70);
  }
}
