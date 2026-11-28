package com.willmolloy.leetcode.problemset.algorithms.medium

final class P189RotateArrayScala extends P189RotateArray {

  override def rotate(nums: Array[Int], k: Int): Unit = {
    var res = nums
    0 until k foreach (_ => res = res.takeRight(1) ++ res.take(nums.length - 1))
    res.copyToArray(nums)
  }
}
