package com.willmolloy.geeksforgeeks.interviews.linkedlist;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/**
 * <a
 * href=https://www.geeksforgeeks.org/compare-two-strings-represented-as-linked-lists/>https://www.geeksforgeeks.org/compare-two-strings-represented-as-linked-lists/</a>.
 *
 * <p>O(n)
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class CompareLinkedListStrings {

  // Works like string compare.
  // Equal -> 0
  // node1 lexicographically < node2 -> -1
  // node1 lexicographically > node2 -> 1
  int compare(Node node1, Node node2) {
    while (node1 != null && node2 != null) {
      if (node1.data > node2.data) {
        return 1;
      } else if (node1.data < node2.data) {
        return -1;
      }
      node1 = node1.next;
      node2 = node2.next;
    }
    if (node1 != null) {
      return -1;
    } else if (node2 != null) {
      return 1;
    } else {
      return 0;
    }
  }

  /** List node. */
  @SuppressFBWarnings("UWF_NULL_FIELD")
  private final class Node {
    char data;
    Node next;

    Node(char d) {
      data = d;
      next = null;
    }
  }
}
