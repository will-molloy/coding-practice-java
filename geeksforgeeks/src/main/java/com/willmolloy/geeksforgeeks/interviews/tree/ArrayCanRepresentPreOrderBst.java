package com.willmolloy.geeksforgeeks.interviews.tree;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * <a
 * href=https://www.geeksforgeeks.org/check-if-a-given-array-can-represent-preorder-traversal-of-binary-search-tree/>https://www.geeksforgeeks.org/check-if-a-given-array-can-represent-preorder-traversal-of-binary-search-tree/</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class ArrayCanRepresentPreOrderBst {

  boolean canRepresent(int[] preOrder) {
    Deque<Integer> stack = new ArrayDeque<>();

    int root = Integer.MIN_VALUE;

    for (int i : preOrder) {
      // Node on right cannot be smaller than root
      if (i < root) {
        return false;
      }

      // Make root last element less than i (i.e. top of stack -> added last -> parent)
      while (!stack.isEmpty() && stack.peek() < i) {
        root = stack.pop();
      }
      stack.push(i);
    }
    return true;
  }
}
