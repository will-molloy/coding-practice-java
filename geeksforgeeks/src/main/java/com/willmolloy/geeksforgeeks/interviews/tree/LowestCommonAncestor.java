package com.willmolloy.geeksforgeeks.interviews.tree;

import com.willmolloy.leetcode.common.TreeNode;

/**
 * <a
 * href=https://www.geeksforgeeks.org/lowest-common-ancestor-in-a-binary-search-tree/>https://www.geeksforgeeks.org/lowest-common-ancestor-in-a-binary-search-tree/</a>.
 *
 * <p>The lcaBt of n1 and n2 in T is the shared ancestor of n1 and n2 that is located farthest from
 * the root.
 *
 * <p>Computation of lowest common ancestors may be useful, for instance, as part of a procedure for
 * determining the distance between pairs of nodes in a tree: the distance from n1 to n2 can be
 * computed as the distance from the root to n1, plus the distance from the root to n2, minus twice
 * the distance from the root to their lowest common ancestor.
 *
 * <p>i.e. dist(n1, n2) = dist(root, n1) + dist(root, n2) - 2(lcaBt(n1, n2))
 *
 * <p>Runs in O(log n) (assuming balanced) else say O(h) (tree height)
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class LowestCommonAncestor {

  private TreeNode lcaBst(TreeNode node, int n1, int n2) {
    if (node == null) {
      return null;
    }
    if (n1 < node.val && n2 < node.val) {
      return lcaBst(node.left, n1, n2);
    }
    if (n1 > node.val && n2 > node.val) {
      return lcaBst(node.right, n1, n2);
    }
    return node;
  }

  // If n1 or n2 not in tree will return null safely
  private TreeNode lcaBt(TreeNode root, int n1, int n2) {
    if (root == null) {
      return null;
    }
    if (root.val == n1 || root.val == n2) {
      return root;
    }
    TreeNode leftLca = lcaBt(root.left, n1, n2);
    TreeNode rightLca = lcaBt(root.right, n1, n2);
    if (leftLca != null && rightLca != null) {
      return root;
    }
    if (leftLca == null) {
      return rightLca;
    } else {
      return leftLca;
    }
  }
}
