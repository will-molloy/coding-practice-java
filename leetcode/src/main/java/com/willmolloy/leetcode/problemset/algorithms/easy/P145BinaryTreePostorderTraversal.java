package com.willmolloy.leetcode.problemset.algorithms.easy;

import com.willmolloy.leetcode.common.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * <a
 * href=https://leetcode.com/problems/binary-tree-postorder-traversal>https://leetcode.com/problems/binary-tree-postorder-traversal</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P145BinaryTreePostorderTraversal {

  public List<Integer> postorderTraversal(TreeNode root) {
    return postOrderTraversal(root, new ArrayList<>());
  }

  private List<Integer> postOrderTraversal(TreeNode node, List<Integer> result) {
    if (node != null) {
      postOrderTraversal(node.left, result);
      postOrderTraversal(node.right, result);
      result.add(node.val);
    }
    return result;
  }
}
