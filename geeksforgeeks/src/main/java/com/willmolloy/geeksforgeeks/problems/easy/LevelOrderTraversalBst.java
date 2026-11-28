package com.willmolloy.geeksforgeeks.problems.easy;

import com.willmolloy.leetcode.common.TreeNode;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * <a
 * href=https://www.geeksforgeeks.org/level-order-tree-traversal/>https://www.geeksforgeeks.org/level-order-tree-traversal/</a>.
 *
 * <p>Different to leetcode in that prints in 1d array rather than 2d array of separated levels
 * (simpler) Therefore just a BFS
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class LevelOrderTraversalBst {

  List<TreeNode> levelOrder(TreeNode root) {
    Queue<TreeNode> queue = new LinkedList<>();
    List<TreeNode> order = new ArrayList<>();
    queue.add(root);

    while (!queue.isEmpty()) {
      TreeNode node = queue.poll();
      order.add(node);
      if (node.left != null) {
        queue.add(node.left);
      }
      if (node.right != null) {
        queue.add(node.right);
      }
    }
    return order;
  }
}
