package com.willmolloy.geeksforgeeks.interviews.tree;

import com.willmolloy.leetcode.common.TreeNode;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <a
 * href=https://www.geeksforgeeks.org/check-binary-tree-subtree-another-binary-tree-set-2/>https://www.geeksforgeeks.org/check-binary-tree-subtree-another-binary-tree-set-2/</a>.
 *
 * <p>O((n + m)^2): Find matching node and verify is same tree, if yes TRUE, if not try left/right
 * on tree 1 O(n + m): Run pre and inorder traversals (O(2(n + m)), if t2 inorder is subset of t1
 * inorder AND t2 preorder is subset of t1 preorder then it is a subtree
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class BinaryTreeIsSubtree {

  private BinaryTreeIsSubtree() {}

  // Overall O(n^2)
  // O(n):
  private static boolean isSubtree(TreeNode t1, TreeNode t2) {
    if (t1 == null && t2 == null) {
      return true;
    }
    if (t1 == null) {
      return false;
    }
    // O(n) calls each node -> O(n^2)
    if (isSameTree(t1, t2)) {
      return true;
    } else {
      return isSubtree(t1.left, t2) || isSubtree(t1.right, t2);
    }
  }

  // O(n)
  private static boolean isSameTree(TreeNode t1, TreeNode t2) {
    if (t1 == null && t2 == null) {
      return true;
    }
    if (t1 == null || t2 == null) {
      return false;
    }
    return t1.val == t2.val && isSameTree(t1.left, t2.left) && isSameTree(t1.right, t2.right);
  }

  // O(n) solution
  public static boolean isSubtreeFaster(TreeNode t1, TreeNode t2) {
    String t1Inorder =
        inorder(t1, new ArrayList<>()).stream().map(Object::toString).collect(Collectors.joining());
    String t2Inorder =
        inorder(t2, new ArrayList<>()).stream().map(Object::toString).collect(Collectors.joining());
    String t1Preorder =
        preorder(t2, new ArrayList<>()).stream()
            .map(Object::toString)
            .collect(Collectors.joining());
    String t2Preorder =
        preorder(t2, new ArrayList<>()).stream()
            .map(Object::toString)
            .collect(Collectors.joining());
    return t1Inorder.contains(t2Inorder) && t1Preorder.contains(t2Preorder);
  }

  private static List<Integer> inorder(TreeNode t1, List<Integer> result) {
    if (t1 != null) {
      inorder(t1.left, result);
      result.add(t1.val);
      inorder(t1.right, result);
    }
    return result;
  }

  private static List<Integer> preorder(TreeNode t1, List<Integer> result) {
    if (t1 != null) {
      result.add(t1.val);
      preorder(t1.left, result);
      preorder(t1.right, result);
    }
    return result;
  }
}
