package com.willmolloy.leetcode.problemset.algorithms.hard;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * <a
 * href=https://leetcode.com/problems/sliding-window-median>https://leetcode.com/problems/sliding-window-median</a>.
 *
 * @see P295FindMedianFromDataStream
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P480SlidingWindowMedian {

  /**
   * Similar to running median problem with extra step (removal) Simply implement removal function
   * and rebalance after BOTH removal and insertion.
   *
   * <p>Idea: - Keep balanced max/min heaps (either same size or one greater by 1) - Add to max heap
   * by default, add to min heap only if number is bigger -> (max heap smaller values, min heap
   * bigger values) - Rebalance by polling larger heap - Median is head of larger heap, or average
   * of both heads if same size - Makes sense, removing big key from minHeap, small key from maxHeap
   * -> Middle key if they're kept balanced
   */
  public double[] medianSlidingWindow(int[] nums, int k) {
    double[] result = new double[nums.length - k + 1];
    PriorityQueue<Long> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    PriorityQueue<Long> minHeap = new PriorityQueue<>();
    for (int i = 0; i <= nums.length; i++) {
      if (i >= k) {
        result[i - k] = median(minHeap, maxHeap);
        remove(minHeap, maxHeap, nums[i - k]);
        rebalance(minHeap, maxHeap);
      }
      if (i < nums.length) {
        insert(minHeap, maxHeap, nums[i]);
        rebalance(minHeap, maxHeap);
      }
    }
    return result;
  }

  private void insert(PriorityQueue<Long> minHeap, PriorityQueue<Long> maxHeap, long num) {
    if (maxHeap.isEmpty() || num < maxHeap.peek()) {
      maxHeap.add(num);
    } else {
      minHeap.add(num);
    }
  }

  private void rebalance(PriorityQueue<Long> minHeap, PriorityQueue<Long> maxHeap) {
    while (Math.abs(minHeap.size() - maxHeap.size()) > 1) {
      PriorityQueue<Long> larger = maxHeap.size() > minHeap.size() ? maxHeap : minHeap;
      PriorityQueue<Long> smaller = maxHeap.size() > minHeap.size() ? minHeap : maxHeap;
      smaller.add(larger.remove());
    }
  }

  private void remove(PriorityQueue<Long> minHeap, PriorityQueue<Long> maxHeap, long num) {
    boolean removed = minHeap.remove(num);
    if (!removed) {
      maxHeap.remove(num);
    }
  }

  private double median(PriorityQueue<Long> minHeap, PriorityQueue<Long> maxHeap) {
    if (maxHeap.size() == minHeap.size()) {
      return (maxHeap.peek() + minHeap.peek()) / 2d;
    } else {
      PriorityQueue<Long> largerHeap = maxHeap.size() > minHeap.size() ? maxHeap : minHeap;
      return (double) largerHeap.peek();
    }
  }
}
