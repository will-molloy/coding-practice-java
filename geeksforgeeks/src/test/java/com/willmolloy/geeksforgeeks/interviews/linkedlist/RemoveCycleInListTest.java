package com.willmolloy.geeksforgeeks.interviews.linkedlist;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.leetcode.common.ListNode;
import org.junit.jupiter.api.Test;

/**
 * RemoveCycleInListTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class RemoveCycleInListTest {

  private final RemoveCycleInList removeCycle = new RemoveCycleInList();

  @Test
  void oneNode() {
    ListNode head = new ListNode(1);
    head.next = head;
    assertThat(removeCycle.removeTheLoop(head)).isEqualTo(ListNode.of(1));
  }

  @Test
  void twoNode() {
    ListNode head = new ListNode(1);
    head.next = new ListNode(2);
    head.next.next = head;
    assertThat(removeCycle.removeTheLoop(head)).isEqualTo(ListNode.of(1, 2));
  }

  @Test
  void threeNode() {
    ListNode head = new ListNode(1);
    head.next = new ListNode(2);
    head.next.next = new ListNode(3);
    head.next.next.next = head;
    assertThat(removeCycle.removeTheLoop(head)).isEqualTo(ListNode.of(1, 2, 3));
  }

  @Test
  void fourNode() {
    ListNode head = new ListNode(1);
    head.next = new ListNode(2);
    head.next.next = new ListNode(3);
    head.next.next.next = new ListNode(4);
    head.next.next.next.next = head;
    assertThat(removeCycle.removeTheLoop(head)).isEqualTo(ListNode.of(1, 2, 3, 4));
  }

  @Test
  void fiveNodeNoCycle() {
    ListNode head = ListNode.of(1, 2, 3, 4, 5);
    assertThat(removeCycle.removeTheLoop(head)).isEqualTo(ListNode.of(1, 2, 3, 4, 5));
  }
}
