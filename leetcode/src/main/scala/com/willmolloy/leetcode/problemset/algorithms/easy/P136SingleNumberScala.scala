package com.willmolloy.leetcode.problemset.algorithms.easy

final class P136SingleNumberScala extends P136SingleNumber {

  override def singleNumber(nums: Array[Int]): Int = {
    nums.reduce(_ ^ _)
  }
}
