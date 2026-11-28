package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.leetcode.common.TreeNode;
import org.junit.jupiter.api.Test;

/**
 * P501FindModeInBinarySearchTreeTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P501FindModeInBinarySearchTreeTest {

  private final P501FindModeInBinarySearchTree fun = new P501FindModeInBinarySearchTree();

  @Test
  void singleMode() {
    TreeNode root = new TreeNode(1);
    root.right = new TreeNode(2);
    root.right.left = new TreeNode(2);
    assertThat(fun.findMode(root)).asList().containsExactly(2);
  }

  @Test
  void twoModes() {
    TreeNode root = new TreeNode(1);
    root.right = new TreeNode(2);
    root.right.left = new TreeNode(2);
    root.left = new TreeNode(1);
    assertThat(fun.findMode(root)).asList().containsExactly(1, 2);
  }
}
