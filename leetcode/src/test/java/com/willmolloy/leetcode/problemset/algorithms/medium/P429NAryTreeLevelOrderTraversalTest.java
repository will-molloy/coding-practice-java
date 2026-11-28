package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.leetcode.problemset.algorithms.medium.P429NAryTreeLevelOrderTraversal.Node;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * P429NAryTreeLevelOrderTraversalTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P429NAryTreeLevelOrderTraversalTest {

  private final P429NAryTreeLevelOrderTraversal fun = new P429NAryTreeLevelOrderTraversal();

  @Test
  void threeAry() {
    Node root = new Node(1);
    root.children.add(new Node(3));
    root.children.add(new Node(2));
    root.children.add(new Node(4));
    root.children.get(0).children.add(new Node(5));
    root.children.get(0).children.add(new Node(6));
    assertThat(fun.levelOrder(root))
        .containsExactly(List.of(1), List.of(3, 2, 4), List.of(5, 6))
        .inOrder();
  }

  @Test
  void empty() {
    assertThat(fun.levelOrder(null)).isEmpty();
  }
}
