package com.willmolloy.geeksforgeeks.interviews.linkedlist;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * FlattenAndSortListTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class FlattenAndSortListTest {

  @Test
  void gfgExample() {
    FlattenAndSortList obj = new FlattenAndSortList();
    FlattenAndSortList.Node head = obj.new Node(5);
    head.next = obj.new Node(10);
    head.next.next = obj.new Node(19);
    head.next.next.next = obj.new Node(28);
    FlattenAndSortList.Node bottom1 = obj.new Node(7);
    bottom1.next = obj.new Node(8);
    bottom1.next.next = obj.new Node(30);
    FlattenAndSortList.Node bottom2 = obj.new Node(20);
    FlattenAndSortList.Node bottom3 = obj.new Node(22);
    bottom3.next = obj.new Node(50);
    FlattenAndSortList.Node bottom4 = obj.new Node(35);
    bottom4.next = obj.new Node(40);
    bottom4.next.next = obj.new Node(45);
    head.bottom = bottom1;
    head.next.bottom = bottom2;
    head.next.next.bottom = bottom3;
    head.next.next.next.bottom = bottom4;
    FlattenAndSortList.Node result = obj.new Node(5, 7, 8, 10, 19, 20, 22, 28, 30, 35, 40, 45, 50);
    assertThat(new FlattenAndSortList().flattenAndSort(head)).isEqualTo(result);
  }
}
