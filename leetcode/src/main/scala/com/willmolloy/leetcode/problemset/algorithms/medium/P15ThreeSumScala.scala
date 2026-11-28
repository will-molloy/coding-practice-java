package com.willmolloy.leetcode.problemset.algorithms.medium

import scala.collection.mutable
import scala.jdk.CollectionConverters.*

final class P15ThreeSumScala extends P15ThreeSum {

  override def threeSum(nums: Array[Int]): java.util.List[java.util.List[Integer]] =
    apply(nums).map(_.map(Int.box).asJava).asJava

  private def apply(nums: Array[Int], target: Int = 0): List[List[Int]] = {
    require(nums.length >= 3)

    val arr = nums.sorted // can sort first since O(n log n) < O(n ^ 2)

    val res = mutable.Set[Seq[Int]]()

    var anchor = 0 // anchor point, create two pointer sliding window from this
    while (anchor < arr.length - 2 && arr(anchor) <= target) {
      var l = anchor + 1
      var r = arr.length - 1

      while (l < r) {
        val sum = arr(anchor) + arr(l) + arr(r)

        if (sum == 0) {
          res += Seq(arr(anchor), arr(l), arr(r))
        }
        if (sum <= target) { // Need more (use bigger numbers)
          while (l + 1 < r && arr(l) == arr(l + 1)) { // Scan over duplicates
            l += 1
          }
          l += 1
        }
        if (sum >= target) { // Need less (use smaller numbers)
          while (l < r - 1 && arr(r) == arr(r - 1)) { // Scan over duplicates
            r -= 1
          }
          r -= 1
        }
      }

      while (anchor + 1 < arr.length - 2 && arr(anchor) == arr(anchor + 1)) { // scan over duplicates
        anchor += 1
      }
      anchor += 1
    }

    res.map(_.toList).toList.distinct
  }
}
