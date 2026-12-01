package com.willmolloy.leetcode.problemset.algorithms.easy;

/**
 * <a
 * href=https://leetcode.com/problems/maximum-subarray>https://leetcode.com/problems/maximum-subarray</a>.
 *
 * @see com.willmolloy.leetcode.problemset.algorithms.medium.P1695MaximumErasureValue
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P53MaximumSubarray {

  int maxSubArray(int[] nums);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n)
   *
   * <p>Space: O(1)
   *
   * <p>Key idea: leaving out negative prefixes/suffixes from the sum (which may include positive
   * values).
   *
   * @see <a href=https://www.youtube.com/watch?v=umt7t1_X8Rc>Errichto's video</a>
   * @see <a href=https://en.wikipedia.org/wiki/Maximum_subarray_proble>Kadane's algorithm</a>
   */
  final class Java implements P53MaximumSubarray {

    @Override
    public int maxSubArray(int[] nums) {
      if (nums.length == 0) {
        return 0;
      }

      int max = Integer.MIN_VALUE;
      int current = 0;
      for (int num : nums) {
        current += num;
        max = Math.max(max, current);
        current = Math.max(0, current);
      }
      return max;
    }
  }
}
