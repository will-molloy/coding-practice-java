package com.willmolloy.leetcode.problemset.algorithms.medium

/**
 * Created by Will on 23/01/2019
 *
 * Description: Given n non-negative integers a1, a2, ..., an , where each represents a point at
 * coordinate (i, ai). n vertical lines are drawn such that the two endpoints of line i is at (i,
 * ai) and (i, 0). Find two lines, which together with x-axis forms a container, such that the
 * container contains the most water.
 *
 * Runtime: O(n) with two pointers, O(n * n) with nested loop brute force
 *
 * External links: https://leetcode.com/problems/container-with-most-water/
 */
final class P11ContainerWithMostWaterScala extends P11ContainerWithMostWater {

  override def maxArea(height: Array[Int]): Int = {
    var best = Int.MinValue
    var left = 0
    var right = height.length - 1

    while (left < right) {
      best = Math.max(best, area(left, height(left), right, height(right)))
      // Move pointer with smaller value inward (guaranteed cannot be better for area)
      if (height(left) < height(right)) {
        left += 1
      } else {
        right -= 1
      }
    }
    best
  }

  private def area(x1: Int, y1: Int, x2: Int, y2: Int): Int = (x2 - x1) * Math.min(y1, y2)
}
