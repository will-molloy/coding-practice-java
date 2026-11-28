package com.willmolloy.leetcode.problemset.algorithms.easy

final class P7ReverseIntegerScala extends P7ReverseInteger {

  override def reverse(x: Int): Int = {
    val neg = x < 0
    var varIn = if (neg) {
      x * -1
    } else {
      x
    }

    var out = 0
    while (varIn > 0) {
      val lowestDigit = varIn % 10
      val newOut = out * 10 + lowestDigit
      // Overflow check
      if ((newOut - lowestDigit) / 10 != out) {
        return 0
      }
      out = newOut
      varIn /= 10
    }
    if (neg) {
      out * -1
    } else {
      out
    }
  }
}
