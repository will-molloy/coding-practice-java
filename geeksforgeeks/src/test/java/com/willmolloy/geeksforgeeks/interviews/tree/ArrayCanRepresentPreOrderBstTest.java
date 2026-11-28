package com.willmolloy.geeksforgeeks.interviews.tree;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * ArrayCanRepresentPreOrderBstTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class ArrayCanRepresentPreOrderBstTest {

  @Test
  void canRepresent() {
    assertThat(new ArrayCanRepresentPreOrderBst().canRepresent(new int[] {40, 30, 35, 80, 100}))
        .isTrue();
  }

  @Test
  void cannotRepresent() {
    assertThat(new ArrayCanRepresentPreOrderBst().canRepresent(new int[] {40, 30, 35, 20, 80, 100}))
        .isFalse();
  }
}
