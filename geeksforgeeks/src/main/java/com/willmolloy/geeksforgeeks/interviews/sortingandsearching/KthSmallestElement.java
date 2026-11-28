package com.willmolloy.geeksforgeeks.interviews.sortingandsearching;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * <a
 * href=https://www.geeksforgeeks.org/kth-smallestlargest-element-unsorted-array-set-2-expected-linear-time/>https://www.geeksforgeeks.org/kth-smallestlargest-element-unsorted-array-set-2-expected-linear-time/</a>.
 *
 * <p>O(n log k) with priority queue (heap) Can use quick select (based on quick sort), O(n^2) worst
 * case but O(n) typically.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class KthSmallestElement {

  public int kthSmallest(int[] arr, int k) {
    Queue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
    for (int i : arr) {
      if (maxHeap.size() < k) {
        maxHeap.add(i);
      } else {
        if (i < maxHeap.peek()) {
          maxHeap.remove();
          maxHeap.add(i);
        }
      }
    }
    return maxHeap.size() > 0 ? maxHeap.peek() : -1;
  }
}
