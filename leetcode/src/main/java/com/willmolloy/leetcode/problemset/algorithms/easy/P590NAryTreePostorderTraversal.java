package com.willmolloy.leetcode.problemset.algorithms.easy;

import java.util.ArrayList;
import java.util.List;

/**
 * <a
 * href=https://leetcode.com/problems/n-ary-tree-postorder-traversal>https://leetcode.com/problems/n-ary-tree-postorder-traversal</a>.
 *
 * @see P589NAryTreePreorderTraversal
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P590NAryTreePostorderTraversal {

  public List<Integer> postorder(Node root) {
    return postorder(root, new ArrayList<>());
  }

  private List<Integer> postorder(Node node, List<Integer> order) {
    if (node != null) {
      for (Node n : node.children) {
        postorder(n, order);
      }
      order.add(node.val);
    }
    return order;
  }

  /** N-ary tree node. */
  static final class Node {
    final int val;
    final List<Node> children = new ArrayList<>();

    Node(int val) {
      this.val = val;
    }
  }
}
