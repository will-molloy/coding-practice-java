package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.leetcode.problemset.algorithms.easy.P590NAryTreePostorderTraversal.Node;
import org.junit.jupiter.api.Test;

/**
 * P590NAryTreePostorderTraversalTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P590NAryTreePostorderTraversalTest {

  private final P590NAryTreePostorderTraversal fun = new P590NAryTreePostorderTraversal();

  @Test
  void threeAry() {
    Node root = new Node(1);
    root.children.add(new Node(3));
    root.children.add(new Node(2));
    root.children.add(new Node(4));
    root.children.get(0).children.add(new Node(5));
    root.children.get(0).children.add(new Node(6));
    assertThat(fun.postorder(root)).containsExactly(5, 6, 3, 2, 4, 1).inOrder();
  }
}
