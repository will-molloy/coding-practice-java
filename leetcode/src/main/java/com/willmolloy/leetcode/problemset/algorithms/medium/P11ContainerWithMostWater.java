package com.willmolloy.leetcode.problemset.algorithms.medium;

/**
 * <a
 * href=https://leetcode.com/problems/container-with-most-water>https://leetcode.com/problems/container-with-most-water</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P11ContainerWithMostWater {

  int maxArea(int[] height);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n) single pass on each element (two pointers), O(1) memory too
   */
  final class Java implements P11ContainerWithMostWater {

    @Override
    public int maxArea(int[] height) {
      int maxArea = 0;
      int l = 0;
      int r = height.length - 1;

      while (l < r) {
        int y;
        int x = r - l;
        // always move in the minimum of the two heights (greedy)
        // have to use the minimum height as per the problem definition (must form a rectangle)
        if (height[l] < height[r]) {
          y = height[l];
          l += 1;
        } else {
          y = height[r];
          r -= 1;
        }
        maxArea = Math.max(x * y, maxArea);
      }
      return maxArea;
    }
  }
}
