package com.willmolloy.leetcode.problemset.algorithms.easy;

import com.willmolloy.leetcode.common.TreeNode;

/**
 * <a
 * href=https://leetcode.com/problems/subtree-of-another-tree>https://leetcode.com/problems/subtree-of-another-tree</a>.
 *
 * @see P100SameTree
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P572SubtreeOfAnotherTree {

  public boolean isSubtree(TreeNode s, TreeNode t) {
    if (equal(s, t)) {
      return true;
    }
    if (s == null) {
      return false;
    }
    return isSubtree(s.left, t) || isSubtree(s.right, t);
  }

  private boolean equal(TreeNode s, TreeNode t) {
    if (s == null && t == null) {
      return true;
    }
    if (s == null || t == null || s.val != t.val) {
      return false;
    }
    return equal(s.left, t.left) && equal(s.right, t.right);
  }
}
