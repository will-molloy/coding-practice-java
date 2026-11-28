package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.leetcode.common.TreeNode;
import org.junit.jupiter.api.Test;

/**
 * P572SubtreeOfAnotherTreeTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P572SubtreeOfAnotherTreeTest {

  private final P572SubtreeOfAnotherTree fun = new P572SubtreeOfAnotherTree();

  private final TreeNode sRoot = TreeNode.fromLevelOrder(3, 4, 5, 1, 2);

  @Test
  void isSubtree() {
    TreeNode tRoot = TreeNode.fromLevelOrder(4, 1, 2);
    assertThat(fun.isSubtree(sRoot, tRoot)).isTrue();
  }

  @Test
  void isNotSubtree() {
    TreeNode tRoot = TreeNode.fromLevelOrder(4, 1, 0);
    assertThat(fun.isSubtree(sRoot, tRoot)).isFalse();
  }
}
