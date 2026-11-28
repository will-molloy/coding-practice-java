package com.willmolloy.geeksforgeeks.interviews.linkedlist;

import com.willmolloy.leetcode.common.ListNode;

/**
 * <a
 * href=https://www.geeksforgeeks.org/given-a-linked-list-which-is-sorted-how-will-you-insert-in-sorted-way/>https://www.geeksforgeeks.org/given-a-linked-list-which-is-sorted-how-will-you-insert-in-sorted-way/</a>.
 *
 * <p>O(n)
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class InsertNodeInSortedPosition {

  ListNode sortedInsert(ListNode head, int key) {
    ListNode node = new ListNode(key);
    if (head == null || head.val > key) {
      node.next = head;
      return node;
    }

    ListNode prev = head;
    ListNode next = head.next;
    while (true) {
      if (next == null || next.val > key) {
        prev.next = node;
        node.next = next;
        break;
      }
      prev = next;
      next = next.next;
    }
    return head;
  }
}
