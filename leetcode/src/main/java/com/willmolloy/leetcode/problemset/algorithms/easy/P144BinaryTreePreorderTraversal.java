package com.willmolloy.leetcode.problemset.algorithms.easy;

import com.willmolloy.leetcode.common.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * <a
 * href=https://leetcode.com/problems/binary-tree-preorder-traversal>https://leetcode.com/problems/binary-tree-preorder-traversal</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P144BinaryTreePreorderTraversal {

  public List<Integer> preorderTraversal(TreeNode root) {
    return preorderTraversal(root, new ArrayList<>());
  }

  private List<Integer> preorderTraversal(TreeNode node, List<Integer> order) {
    if (node != null) {
      order.add(node.val);
      preorderTraversal(node.left, order);
      preorderTraversal(node.right, order);
    }
    return order;
  }
}
