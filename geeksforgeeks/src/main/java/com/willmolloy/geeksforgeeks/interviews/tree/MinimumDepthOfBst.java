package com.willmolloy.geeksforgeeks.interviews.tree;

import com.willmolloy.leetcode.common.TreeNode;

/**
 * <a
 * href=https://practice.geeksforgeeks.org/problems/minimum-depth-of-a-binary-tree/1>https://practice.geeksforgeeks.org/problems/minimum-depth-of-a-binary-tree/1</a>.
 *
 * <p>O(n)
 *
 * <p>Optimisation: - Keep track of current min, if exceed this return early - OR just do level
 * order traversal (BFS) and return depth of first leaf
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class MinimumDepthOfBst {

  private int minDepth(TreeNode root) {
    if (root == null) {
      return 0;
    }
    return Math.min(minDepth(root.left), minDepth(root.right)) + 1;
  }
}
