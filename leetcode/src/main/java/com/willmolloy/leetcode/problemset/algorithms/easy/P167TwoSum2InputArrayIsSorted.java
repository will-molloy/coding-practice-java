package com.willmolloy.leetcode.problemset.algorithms.easy;

/**
 * <a
 * href=https://leetcode.com/problems/two-sum-ii-input-array-is-sorted>https://leetcode.com/problems/two-sum-ii-input-array-is-sorted</a>.
 *
 * @see P1TwoSum
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P167TwoSum2InputArrayIsSorted {

  public int[] twoSum(int[] nums, int target) {
    int high = nums.length - 1;
    int low = 0;
    while (low < high) {
      int sum = nums[low] + nums[high];
      if (sum == target) {
        return new int[] {low + 1, high + 1};
      } else if (sum < target) {
        low++;
      } else {
        high--;
      }
    }
    return new int[] {};
  }
}
