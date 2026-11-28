package com.willmolloy.leetcode.problemset.algorithms.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * <a
 * href=https://leetcode.com/problems/n-ary-tree-level-order-traversal>https://leetcode.com/problems/n-ary-tree-level-order-traversal</a>.
 *
 * <p>Also applies to 'value of deepest node' problem, just the last row in the result.
 *
 * @see P102BinaryTreeLevelOrderTraversal
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P429NAryTreeLevelOrderTraversal {

  public List<List<Integer>> levelOrder(Node root) {
    return levelOrder(root, 0, new ArrayList<>());
  }

  private List<List<Integer>> levelOrder(Node node, int level, List<List<Integer>> order) {
    if (node == null) {
      return order;
    }
    List<Integer> list = order.size() > level ? order.get(level) : new ArrayList<>();
    list.add(node.val);
    if (order.size() <= level) {
      order.add(list);
    }
    for (Node n : node.children) {
      levelOrder(n, level + 1, order);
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
