package com.willmolloy.geeksforgeeks.interviews.tree;

import com.willmolloy.leetcode.common.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * Converts a BST pre-order traversal to post-order.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class PreOrderToPostOrderBst {

  List<Integer> preOrderToPostOrder(int[] preOrder) {
    TreeNode root = buildBst(preOrder);
    return postOrder(root);
  }

  private TreeNode buildBst(int[] a) {
    if (a.length < 1) {
      return null;
    }
    TreeNode root = new TreeNode(a[0]);
    for (int i = 1; i < a.length; i++) {
      TreeNode node = new TreeNode(a[i]);
      insert(node, root);
    }
    return root;
  }

  private void insert(TreeNode node, TreeNode root) {
    if (root.left == null && node.val <= root.val) {
      root.left = node;
    } else if (root.right == null && node.val > root.val) {
      root.right = node;
    } else {
      if (node.val <= root.val) {
        insert(node, root.left);
      } else {
        insert(node, root.right);
      }
    }
  }

  private List<Integer> postOrder(TreeNode root) {
    return postOrder(root, new ArrayList<>());
  }

  private List<Integer> postOrder(TreeNode root, List<Integer> result) {
    if (root != null) {
      postOrder(root.left, result);
      postOrder(root.right, result);
      result.add(root.val);
    }
    return result;
  }
}
