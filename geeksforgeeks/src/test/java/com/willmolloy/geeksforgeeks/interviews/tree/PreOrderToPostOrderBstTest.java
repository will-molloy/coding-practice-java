package com.willmolloy.geeksforgeeks.interviews.tree;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * PreOrderToPostOrderBstTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class PreOrderToPostOrderBstTest {

  @Test
  void unsortedArrayValid() {
    assertThat(new PreOrderToPostOrderBst().preOrderToPostOrder(new int[] {40, 30, 35, 80, 100}))
        .containsExactly(35, 30, 100, 80, 40)
        .inOrder();
  }
}
