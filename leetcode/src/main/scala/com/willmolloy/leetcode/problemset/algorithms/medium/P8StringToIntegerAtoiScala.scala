package com.willmolloy.leetcode.problemset.algorithms.medium

/**
 * Created by Will on 21/01/2019
 *
 * Description: Implement atoi which converts a string to an integer.
 *
 * String can contain no leading non digit characters (other than initial single leading '+' or '-')
 *
 * Runtime: O(n)
 *
 * External links: https://leetcode.com/problems/string-to-integer-atoi/
 */
final class P8StringToIntegerAtoiScala extends P8StringToIntegerAtoi {

  override def myAtoi(str: String): Int = {
    val trimmed = str.trim
    if (trimmed.isEmpty) {
      return 0
    }

    var start = 0
    var sign = 1

    if (trimmed.head == '-') {
      start += 1
      sign = -1
    } else if (trimmed.head == '+') {
      start += 1
    }

    val firstDigitSequence = trimmed.substring(start).takeWhile(_.isDigit)

    if (firstDigitSequence.isEmpty) {
      0
    } else {
      val bigInt = sign * BigInt(firstDigitSequence)
      if (bigInt > Int.MaxValue) {
        Int.MaxValue
      } else if (bigInt < Int.MinValue) {
        Int.MinValue
      } else {
        bigInt.toInt
      }
    }
  }
}
