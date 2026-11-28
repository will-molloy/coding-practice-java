package com.willmolloy.geeksforgeeks.interviews.tree;

import com.willmolloy.leetcode.common.TreeNode;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Full and complete binary tree predicates.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class FullAndCompleteTreeTest {

  /**
   * Is Full Tree predicate.
   *
   * <p>True if all non leaves have both a left and right subtree
   */
  private boolean isFullBinaryTree(TreeNode node) {
    return node == null
        || (((node.left != null && node.right != null) || (node.left == null && node.right == null))
            && isFullBinaryTree(node.left)
            && isFullBinaryTree(node.right));
  }

  /**
   * Is Complete Tree predicate.
   *
   * <p>True if all levels except last have nodes, in last level nodes are as far left as possible
   */
  boolean isCompleteBT(TreeNode root) {
    if (root == null) {
      return true;
    }

    Queue<TreeNode> queue = new LinkedList<>();
    boolean nonFull = false;

    // Level order traversal using queue
    // If find a non full node (check left before right) then cannot find any others
    queue.add(root);
    while (!queue.isEmpty()) {
      TreeNode temp = queue.remove();

      if (temp.left == null) {
        nonFull = true;
      } else {
        if (nonFull) {
          return false;
        }
        queue.add(temp.left);
      }

      if (temp.right == null) {
        nonFull = true;
      } else {
        if (nonFull) {
          return false;
        }
        queue.add(temp.right);
      }
    }
    return true;
  }
}
