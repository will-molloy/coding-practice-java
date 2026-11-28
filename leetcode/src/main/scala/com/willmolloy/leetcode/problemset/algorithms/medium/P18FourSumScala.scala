package com.willmolloy.leetcode.problemset.algorithms.medium

import scala.collection.mutable.ArrayBuffer
import scala.jdk.CollectionConverters.*

/**
 * Created by Will on 9/02/2019
 *
 * Description: 4 ints summing to target.
 *
 * Can write k-sum for this one (runtime doesn't improve anymore).
 *
 * Runtime: O(n^(3)) (O(n^k-1) for k-sum)
 *
 * External links: https://leetcode.com/problems/4sum/
 */
final class P18FourSumScala extends P18FourSum {

  override def fourSum(nums: Array[Int], target: Int): java.util.List[java.util.List[Integer]] =
    fourSumScala(nums, target).map(_.map(Int.box).asJava).asJava

  // Problem can be broken down by:
  // Reduce k sum to k-1 sum
  // Until 2-sum; then solve in O(n)
  private def fourSumScala(nums: Array[Int], target: Int): List[List[Int]] =
    kSum(nums.sorted, target, 4, 0)

  private def kSum(nums: Array[Int], target: Int, k: Int, index: Int): List[List[Int]] = {
    require(k > 1)
    val result = new ArrayBuffer[List[Int]]()

    if (k == 2) {
      twoSumSortedNums(nums, target, index).foreach(result += _)
    } else { // reduce to k-1 sum
      var i = index
      while (i <= nums.length - k) {
        val kMinusOneSumResult = kSum(nums, target - nums(i), k - 1, i + 1)
        // Prepend nums(i) (since shaved off) to results before adding all
        kMinusOneSumResult.map(nums(i) :: _).foreach(result += _)
        // Skip duplicates
        while (i < nums.length - 1 && nums(i) == nums(i + 1)) {
          i += 1
        }
        i += 1
      }
    }
    result.toList
  }

  // (no map since sorted)
  private def twoSumSortedNums(nums: Array[Int], target: Int, index: Int): List[List[Int]] = {
    val result = new ArrayBuffer[List[Int]]()
    var j = nums.length - 1
    var i = index
    while (i < j) {
      val sum = nums(i) + nums(j)

      if (target == sum) {
        result += List(nums(i), nums(j))
        // Skip duplicates
        while (i < j && nums(i) == nums(i + 1)) {
          i += 1
        }
        while (i < j && nums(j) == nums(j - 1)) {
          j -= 1
        }
        i += 1
        j -= 1
      }

      // try larger values
      if (sum < target) {
        i += 1
      }

      // try smaller values
      if (sum > target) {
        j -= 1
      }
    }
    result.toList
  }
}
