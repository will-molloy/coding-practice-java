package com.willmolloy.leetcode.problemset.algorithms.medium;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <a
 * href=https://leetcode.com/problems/top-k-frequent-elements>https://leetcode.com/problems/top-k-frequent-elements/</a>.
 *
 * @see com.willmolloy.leetcode.problemset.algorithms.easy.P414ThirdMaximumNumber
 * @see P692TopKFrequentWords
 * @see P973KClosestPointsToOrigin
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P347TopKFrequentElements {

  int[] topKFrequent(int[] nums, int k);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n * log(k))
   *
   * <p>Extra memory: O(n + k)
   *
   * <p>Key idea: Count frequencies then take top k with heap.
   */
  final class Java implements P347TopKFrequentElements {

    @Override
    public int[] topKFrequent(int[] nums, int k) {
      Map<Integer, Long> freqs =
          Arrays.stream(nums)
              .boxed()
              .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

      PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.comparing(freqs::get));
      for (int i : Arrays.stream(nums).distinct().toArray()) {
        heap.add(i);
        if (heap.size() > k) {
          heap.remove();
        }
      }

      return heap.stream().mapToInt(i -> i).toArray();
    }
  }
}
