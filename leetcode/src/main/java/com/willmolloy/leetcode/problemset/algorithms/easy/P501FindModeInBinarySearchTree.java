package com.willmolloy.leetcode.problemset.algorithms.easy;

import com.willmolloy.leetcode.common.TreeNode;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <a
 * href=https://leetcode.com/problems/find-mode-in-binary-search-tree>https://leetcode.com/problems/find-mode-in-binary-search-tree</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P501FindModeInBinarySearchTree {

  @SuppressFBWarnings(
      value = "UWF_FIELD_NOT_INITIALIZED_IN_CONSTRUCTOR",
      justification = "findMode assigns counts before use")
  private Map<Integer, Integer> counts;

  public int[] findMode(TreeNode root) {
    // Count node occurrences
    counts = new HashMap<>();
    countNodes(root);

    // Filter the most common
    int max = 0;
    List<Integer> maxes = new ArrayList<>();
    for (Map.Entry<Integer, Integer> m : counts.entrySet()) {
      if (m.getValue() >= max) {
        if (m.getValue() > max) {
          max = m.getValue();
          maxes.clear();
        }
        maxes.add(m.getKey());
      }
    }

    // Convert to array
    int[] res = new int[maxes.size()];
    for (int i = 0; i < maxes.size(); i++) {
      res[i] = maxes.get(i);
    }
    return res;
  }

  private void countNodes(TreeNode node) {
    if (node == null) {
      return;
    }
    counts.put(node.val, counts.getOrDefault(node.val, 0) + 1);
    countNodes(node.left);
    countNodes(node.right);
  }
}
