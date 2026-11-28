package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.leetcode.common.TreeNode;
import org.junit.jupiter.api.Test;

/**
 * P653TwoSum4InputIsABstTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P653TwoSum4InputIsABstTest {

  private final P653TwoSum4InputIsABst fun = new P653TwoSum4InputIsABst();

  @Test
  void targetFound() {
    TreeNode root = TreeNode.fromLevelOrder(5, 3, 6, 2, 4, 0, 7);
    assertThat(fun.findTarget(root, 9)).isTrue();
  }

  @Test
  void targetNotFound() {
    TreeNode root = TreeNode.fromLevelOrder(5, 3, 6, 2, 4, 0, 7);
    assertThat(fun.findTarget(root, 28)).isFalse();
  }
}
