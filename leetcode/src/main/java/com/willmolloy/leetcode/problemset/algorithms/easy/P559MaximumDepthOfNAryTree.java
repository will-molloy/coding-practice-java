package com.willmolloy.leetcode.problemset.algorithms.easy;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * <a
 * href=https://leetcode.com/problems/maximum-depth-of-n-ary-tree>https://leetcode.com/problems/maximum-depth-of-n-ary-tree</a>.
 *
 * @see P104MaximumDepthOfBinaryTree
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P559MaximumDepthOfNAryTree {

  public int maxDepth(Node root) {
    if (root == null) {
      return 0;
    }
    int max = 0;
    for (Node n : root.children) {
      max = Math.max(max, maxDepth(n));
    }
    return max + 1;
  }

  /** N-ary tree node. */
  static final class Node {
    @SuppressFBWarnings(value = "URF_UNREAD_FIELD", justification = "Part of the tree shape")
    final int val;

    final List<Node> children = new ArrayList<>();

    Node(int val) {
      this.val = val;
    }
  }
}
