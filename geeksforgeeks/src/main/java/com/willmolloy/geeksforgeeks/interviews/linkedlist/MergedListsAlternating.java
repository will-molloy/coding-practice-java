package com.willmolloy.geeksforgeeks.interviews.linkedlist;

import com.willmolloy.leetcode.common.ListNode;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/**
 * <a
 * href=https://www.geeksforgeeks.org/merge-a-linked-list-into-another-linked-list-at-alternate-positions/>https://www.geeksforgeeks.org/merge-a-linked-list-into-another-linked-list-at-alternate-positions/</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class MergedListsAlternating {

  public TwoLists mergeAlt(ListNode head1, ListNode head2) {
    ListNode mergedHead = head1;
    while (head1 != null && head2 != null) {
      ListNode head1next = head1.next;
      ListNode head2next = head2.next;

      head1.next = head2;
      head1.next.next = head1next;

      head1 = head1next;
      head2 = head2next;
    }

    return new TwoLists(mergedHead, head2);
  }

  /** Merged list and remaining list. */
  @SuppressFBWarnings("URF_UNREAD_FIELD")
  final class TwoLists {
    final ListNode mergedList;
    final ListNode remainingList;

    TwoLists(ListNode mergedList, ListNode remainingList) {
      this.mergedList = mergedList;
      this.remainingList = remainingList;
    }
  }
}
