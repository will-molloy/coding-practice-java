package com.willmolloy.geeksforgeeks.interviews.linkedlist;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Objects;
import java.util.function.Function;

/**
 * <a
 * href=https://practice.geeksforgeeks.org/problems/flattening-a-linked-list/1>https://practice.geeksforgeeks.org/problems/flattening-a-linked-list/1</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class FlattenAndSortList {

  Node flattenAndSort(Node head) {
    Function<Node, Node> flatten = this::flatten;
    Function<Node, Node> sort = this::mergeSort;
    return flatten.andThen(sort).apply(head);
  }

  private Node flatten(Node head) {
    Node node = head;
    while (node != null) {
      Node next = node.next;
      node.next = node.bottom; // Flatten
      node.bottom = null; // Clear bottom list !!

      Node last = last(node); // Use another method so we keep pointer to node
      last.next = next;
      node = next;
    }
    return head;
  }

  private Node last(Node head) {
    Node prev = head;
    while (head != null) {
      prev = head;
      head = head.next;
    }
    return prev;
  }

  private Node mergeSort(Node head) {
    if (head == null || head.next == null) {
      return head;
    }
    Node middle = getMiddle(head);
    Node middleNext = middle.next;
    middle.next = null;

    Node leftList = mergeSort(head);
    Node rightList = mergeSort(middleNext);

    return merge(leftList, rightList);
  }

  private Node getMiddle(Node head) {
    Node slow = head;
    Node fast = head;
    Node prev = null;
    while (fast != null && fast.next != null) {
      prev = slow;
      slow = slow.next;
      fast = fast.next.next;
    }
    return prev;
  }

  private Node merge(Node a, Node b) {
    if (a == null) {
      return b;
    }
    if (b == null) {
      return a;
    }

    Node result;
    if (a.data <= b.data) {
      result = a;
      result.next = merge(a.next, b);
    } else {
      result = b;
      result.next = merge(a, b.next);
    }
    return result;
  }

  /** List node. */
  @SuppressFBWarnings("UWF_NULL_FIELD")
  final class Node {
    int data;
    Node next;
    Node bottom;

    Node(int d) {
      data = d;
    }

    Node(int... d) {
      data = d[0];
      Node node = this;
      for (int i = 1; i < d.length; i++) {
        node.next = new Node(d[i]);
        node = node.next;
      }
    }

    @Override
    public String toString() {
      return "Node{" + "data=" + data + ", next=" + next + ", bottom=" + bottom + '}';
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) {
        return true;
      }
      if (!(o instanceof Node)) {
        return false;
      }
      Node node = (Node) o;
      return data == node.data
          && Objects.equals(next, node.next)
          && Objects.equals(bottom, node.bottom);
    }

    @Override
    public int hashCode() {
      return Objects.hash(data, next, bottom);
    }
  }
}
