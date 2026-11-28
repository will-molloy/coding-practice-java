package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.leetcode.common.TreeNode;
import org.junit.jupiter.api.Test;

/**
 * P145BinaryTreePostorderTraversalTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P145BinaryTreePostorderTraversalTest {

  private final P145BinaryTreePostorderTraversal fun = new P145BinaryTreePostorderTraversal();

  @Test
  void threeNodes() {
    TreeNode root = new TreeNode(1);
    root.right = new TreeNode(2);
    root.right.right = new TreeNode(3);
    assertThat(fun.postorderTraversal(root)).containsExactly(3, 2, 1).inOrder();
  }
}
