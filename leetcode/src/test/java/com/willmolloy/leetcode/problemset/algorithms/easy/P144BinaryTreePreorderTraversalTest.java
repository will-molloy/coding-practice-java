package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.leetcode.common.TreeNode;
import org.junit.jupiter.api.Test;

/**
 * P144BinaryTreePreorderTraversalTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P144BinaryTreePreorderTraversalTest {

  private final P144BinaryTreePreorderTraversal fun = new P144BinaryTreePreorderTraversal();

  @Test
  void threeNodes() {
    TreeNode root = new TreeNode(1);
    root.right = new TreeNode(2);
    root.right.left = new TreeNode(3);
    assertThat(fun.preorderTraversal(root)).containsExactly(1, 2, 3).inOrder();
  }
}
