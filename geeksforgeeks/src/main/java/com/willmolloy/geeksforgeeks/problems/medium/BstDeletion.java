package com.willmolloy.geeksforgeeks.problems.medium;

import com.willmolloy.leetcode.common.TreeNode;

/**
 * <a
 * href=https://www.geeksforgeeks.org/binary-search-tree-set-2-delete/>https://www.geeksforgeeks.org/binary-search-tree-set-2-delete/</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class BstDeletion {

  private TreeNode deleteNode(TreeNode root, int key) {
    if (root == null) {
      return null;
    }

    if (key < root.val) {
      root.left = deleteNode(root.left, key);
    } else if (key > root.val) {
      root.right = deleteNode(root.right, key);
    } else {
      // root.val == key
      if (root.left == null) {
        return root.right;
      } else if (root.right == null) {
        return root.left;
      } else {
        // Root has two children
        // Find inorder successor (min value in RST)
        int successor = minKey(root.right);
        // duplicate it
        TreeNode newRoot = new TreeNode(successor);
        newRoot.left = root.left;
        // remove it from RST
        newRoot.right = deleteNode(root.right, root.val);
        return newRoot;
      }
    }
    return root;
  }

  private int minKey(TreeNode node) {
    // assumes non null input
    if (node.left == null) {
      return node.val;
    } else {
      return minKey(node.left);
    }
  }
}
