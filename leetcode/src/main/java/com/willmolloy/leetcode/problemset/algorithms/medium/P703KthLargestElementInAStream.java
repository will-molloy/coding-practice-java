package com.willmolloy.leetcode.problemset.algorithms.medium;

import java.util.PriorityQueue;

/**
 * <a
 * href=https://leetcode.com/problems/kth-largest-element-in-a-stream>https://leetcode.com/problems/kth-largest-element-in-a-stream</a>.
 *
 * @see P215KthLargestElementInAnArray
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P703KthLargestElementInAStream {

  private final int k;

  private final PriorityQueue<Integer> minheap;

  P703KthLargestElementInAStream(int k, int[] nums) {
    this.k = k;
    this.minheap = new PriorityQueue<>();
    for (int i : nums) {
      add(i);
    }
  }

  public int add(int val) {
    if (minheap.size() < k || minheap.peek() < val) {
      if (minheap.size() == k) {
        minheap.remove();
      }
      minheap.add(val);
    }
    return minheap.peek();
  }
}
