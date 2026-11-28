package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.leetcode.problemset.algorithms.easy.P559MaximumDepthOfNAryTree.Node;
import org.junit.jupiter.api.Test;

/**
 * P559MaximumDepthOfNAryTreeTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P559MaximumDepthOfNAryTreeTest {

  private final P559MaximumDepthOfNAryTree fun = new P559MaximumDepthOfNAryTree();

  @Test
  void deepestOnLeftSide() {
    Node root = new Node(1);
    root.children.add(new Node(3));
    root.children.add(new Node(2));
    root.children.add(new Node(4));
    root.children.get(0).children.add(new Node(5));
    root.children.get(0).children.add(new Node(8));
    root.children.get(0).children.get(1).children.add(new Node(10));
    assertThat(fun.maxDepth(root)).isEqualTo(4);
  }
}
