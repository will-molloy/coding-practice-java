package com.willmolloy.geeksforgeeks.interviews.linkedlist;

/**
 * <a
 * href=https://practice.geeksforgeeks.org/problems/delete-without-head-pointer/1>https://practice.geeksforgeeks.org/problems/delete-without-head-pointer/1</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class DeleteNodeWithoutHead {

  void deleteNode(Node del) {
    // Can assume non null and next is non null
    del.data = del.next.data; // What if data is final..?
    del.next = del.next.next;
  }

  /** List node. */
  final class Node {
    int data;
    Node next;

    Node(int d) {
      data = d;
      next = null;
    }
  }
}
