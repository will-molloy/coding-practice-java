package com.willmolloy.leetcode.problemset.algorithms.medium

final class P50PowXnScala extends P50PowXn {

  override def myPow(x: Double, n: Int): Double = apply(x, n)

  private def apply(x: Double, n: Int): Double = {
    if (n == 0) {
      return 1
    }
    val temp = if (n == Int.MinValue) {
      apply(x, n >> 1)
    } else if (n > 0) {
      apply(x, n / 2)
    } else {
      return 1 / apply(x, -n)
    }
    if (n % 2 == 0) {
      temp * temp
    } else {
      x * temp * temp
    }
  }
}
