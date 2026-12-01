package com.willmolloy.leetcode.problemset.algorithms.easy

/**
 * Created by Will on 19/01/2019
 *
 * Description: Given an integer array nums, find the contiguous subarray (containing at least one
 * number) which has the largest sum and return its sum.
 *
 * Runtime: O(n), can be faster ??? ( log (n) ??? )
 *
 * External links: https://leetcode.com/problems/maximum-subarray/
 */
final class P53MaximumSubarrayScala extends P53MaximumSubarray {

  override def maxSubArray(nums: Array[Int]): Int = {
    if (nums.isEmpty) {
      return 0
    }

    var best = nums.head
    var current = 0
    nums.foreach(i => {
      // Best to start a sum from 0 rather than negative, otherwise subarray sum must be smaller
      // than best subarray sum
      if (current < 0) {
        current = 0
      }
      current += i
      if (current > best) {
        best = current
      }
    })
    best
  }
}
