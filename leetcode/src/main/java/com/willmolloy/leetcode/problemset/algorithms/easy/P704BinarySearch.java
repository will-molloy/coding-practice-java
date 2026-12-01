package com.willmolloy.leetcode.problemset.algorithms.easy;

/**
 * <a
 * href=https://leetcode.com/problems/binary-search>https://leetcode.com/problems/binary-search</a>.
 *
 * @see P35SearchInsertPosition
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P704BinarySearch {

  public int search(int[] nums, int target) {
    int low = 0;
    int high = nums.length - 1;

    while (low <= high) {
      int mid = low + (high - low) / 2;
      if (nums[mid] == target) {
        return mid;
      } else if (nums[mid] < target) {
        low = mid + 1;
      } else {
        high = mid - 1;
      }
    }
    return -1;
  }
}
