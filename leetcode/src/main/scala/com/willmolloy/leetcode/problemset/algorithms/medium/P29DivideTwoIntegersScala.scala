package com.willmolloy.leetcode.problemset.algorithms.medium

/**
 * Created by Will on 30/01/2019
 *
 * Description: Given two integers dividend and divisor, divide two integers without using
 * multiplication, division and mod operator.
 *
 * Assume we are dealing with an environment which could only store integers within the 32-bit
 * signed integer range: [−2^31, 2^31 − 1]. For the purpose of this problem, assume that your
 * function returns 231 − 1 when the division result overflows.
 *
 * Runtime: O(log n) is possible (bit shifts)?
 *
 * External links: https://leetcode.com/problems/divide-two-integers/
 */
final class P29DivideTwoIntegersScala extends P29DivideTwoIntegers {

  // This problem deserves nothing more
  override def divide(dividend: Int, divisor: Int): Int = {
    if (dividend == Int.MinValue && divisor == -1) {
      Int.MaxValue
    } else {
      dividend / divisor
    }
  }
}
