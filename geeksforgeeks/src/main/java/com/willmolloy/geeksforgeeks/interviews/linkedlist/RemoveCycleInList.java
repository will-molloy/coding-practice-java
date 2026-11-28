package com.willmolloy.geeksforgeeks.interviews.linkedlist;

import com.google.common.base.Preconditions;
import com.willmolloy.leetcode.common.ListNode;

/**
 * <a
 * href=https://www.geeksforgeeks.org/detect-and-remove-loop-in-a-linked-list/>https://www.geeksforgeeks.org/detect-and-remove-loop-in-a-linked-list/</a>.
 *
 * <p>O(n)
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class RemoveCycleInList {

  ListNode removeTheLoop(ListNode head) {
    Preconditions.checkNotNull(head);

    ListNode slow = head;
    ListNode fast = head.next;

    while (fast != null && fast.next != null) {
      if (slow.val == fast.val) {
        slow.next = null; // Never NPE count will be 1 in first iteration, prev set after that
        break;
      }
      slow = slow.next;
      fast = fast.next.next;
    }
    return head;
  }
}
