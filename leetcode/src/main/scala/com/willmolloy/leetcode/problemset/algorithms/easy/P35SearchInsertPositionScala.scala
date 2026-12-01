package com.willmolloy.leetcode.problemset.algorithms.easy

import scala.util.boundary
import scala.util.boundary.break

/**
 * Created by Will on 29/01/2019
 *
 * Description: Given a sorted array and a target value, return the index if the target is found. If
 * not, return the index where it would be if it were inserted in order. You may assume no
 * duplicates in the array.
 *
 * Runtime: O(n) (O(log n) binary search is possible?)
 *
 * External links: https://leetcode.com/problems/search-insert-position/
 */
final class P35SearchInsertPositionScala extends P35SearchInsertPosition {

  override def searchInsert(nums: Array[Int], target: Int): Int = boundary {
    if (nums.isEmpty || target <= nums.head) {
      break(0)
    }

    nums.indices.foreach(i => {
      val current = nums(i)

      if (target == current) {
        break(i)
      }

      if (i + 1 < nums.length && target > current && target < nums(i + 1)) {
        break(i + 1)
      }
    })
    nums.length // insert at end
  }
}
