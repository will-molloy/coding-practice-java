package com.willmolloy.geeksforgeeks.interviews.linkedlist;

import com.willmolloy.leetcode.common.ListNode;
import java.util.HashSet;
import java.util.Set;

/**
 * <a
 * href=https://www.geeksforgeeks.org/union-and-intersection-of-two-linked-lists/>https://www.geeksforgeeks.org/union-and-intersection-of-two-linked-lists/</a>.
 *
 * <p>Assuming the lists have unique data elements
 *
 * <p>Option1: Compare every pair O(nm) Option2: Sort and run linear pass taking adjacents (O max(n,
 * m) log max(n, m)) Option3: Use hash table O(n + m) O(n) extra space --> Just hash first list
 * don't know if larger/smaller
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class IntersectionOfTwoLists {

  ListNode intersection(ListNode list1, ListNode list2) {
    Set<Integer> list1Hash = new HashSet<>();
    while (list1 != null) {
      list1Hash.add(list1.val);
      list1 = list1.next;
    }

    ListNode result = new ListNode(0);
    while (list2 != null) {
      if (list1Hash.contains(list2.val)) {
        result.next = new ListNode(list2.val);
      }
      list2 = list2.next;
    }
    return result.next;
  }
}
