package com.willmolloy.geeksforgeeks.interviews.linkedlist;

import com.willmolloy.leetcode.common.ListNode;

/**
 * <a
 * href=https://www.geeksforgeeks.org/reverse-a-list-in-groups-of-given-size/>https://www.geeksforgeeks.org/reverse-a-list-in-groups-of-given-size/</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class ReverseEveryKNodes {

  private ListNode reverse(ListNode head, int k) {
    ListNode prev = null;
    int count = 0;
    ListNode node = head;
    while (node != null && count < k) {
      ListNode next = node.next;
      node.next = prev;
      prev = node;
      node = next;
      count++;
    }

    if (node != null) {
      head.next = reverse(node, k);
    }
    return prev;
  }
}
