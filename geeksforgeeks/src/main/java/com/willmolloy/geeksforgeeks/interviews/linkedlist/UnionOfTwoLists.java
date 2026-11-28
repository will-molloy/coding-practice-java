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
 * <p>Option1: Compare every pair O(nm) Option2: Sort and run linear pass taking singles of
 * adjacents (O max(n, m) log max(n, m)) Option3: Use hash table O(n + m) O(n + m) extra space ->
 * Hash the lists and run over keys
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class UnionOfTwoLists {

  public ListNode union(ListNode list1, ListNode list2) {
    Set<Integer> set = new HashSet<>();
    while (list1 != null) {
      set.add(list1.val);
      list1 = list1.next;
    }
    while (list2 != null) {
      set.add(list2.val);
      list2 = list2.next;
    }

    ListNode result = new ListNode(0);
    for (int i : set) {
      result.next = new ListNode(i);
    }
    return result.next;
  }
}
