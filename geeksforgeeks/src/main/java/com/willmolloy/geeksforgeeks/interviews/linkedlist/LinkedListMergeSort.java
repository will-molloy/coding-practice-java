package com.willmolloy.geeksforgeeks.interviews.linkedlist;

import com.willmolloy.leetcode.common.ListNode;

/**
 * Linked list merge sort.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class LinkedListMergeSort {

  private ListNode mergeSort(ListNode head) {
    if (head == null || head.next == null) {
      return head;
    }
    ListNode middle = getMiddle(head);
    ListNode middleNext = middle.next;
    middle.next = null; // Split the list

    ListNode left = mergeSort(head);
    ListNode right = mergeSort(middleNext);

    return sortedMerge(left, right);
  }

  private ListNode sortedMerge(ListNode a, ListNode b) {
    if (a == null) {
      return b;
    }
    if (b == null) {
      return a;
    }

    ListNode result;
    if (a.val <= b.val) {
      result = a;
      result.next = sortedMerge(a.next, b);
    } else {
      result = b;
      result.next = sortedMerge(a, b.next);
    }
    return result;
  }

  private ListNode getMiddle(ListNode head) {
    ListNode fast = head;
    ListNode slow = head;

    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }
    return slow;
  }
}
