package com.willmolloy.leetcode.problemset.algorithms.easy;

import com.willmolloy.leetcode.common.TreeNode;
import java.util.HashSet;
import java.util.Set;

/**
 * <a
 * href=https://leetcode.com/problems/two-sum-iv-input-is-a-bst>https://leetcode.com/problems/two-sum-iv-input-is-a-bst</a>.
 *
 * @see P1TwoSum
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P653TwoSum4InputIsABst {

  private Set<Integer> set = new HashSet<>();

  public boolean findTarget(TreeNode root, int k) {
    if (root == null) {
      return false;
    }
    if (set.contains(root.val)) {
      return true;
    } else {
      set.add(k - root.val);
      return findTarget(root.left, k) || findTarget(root.right, k);
    }
  }
}
