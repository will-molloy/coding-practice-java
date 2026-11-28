package com.willmolloy.leetcode.problemset.algorithms.easy

/**
 * Created by Will on 26/01/2019
 *
 * Description: Given two binary strings, return their sum (also a binary string).
 *
 * Runtime: O(n) (n = longer of a/b)
 *
 * External links: https://leetcode.com/problems/add-binary/
 */
final class P67AddBinaryScala extends P67AddBinary {

  override def addBinary(a: String, b: String): String = {
    val smaller = if (a.length > b.length) {
      b
    } else {
      a
    }
    val longer = if (a.length > b.length) {
      a
    } else {
      b
    }

    // Exhaust smaller binary number
    val (result, carry) = sumAndCarry("", 0, smaller.length, 0, longer, smaller)

    // Exhaust longer binary number
    val (result2, carry2) = sumAndCarry(result, carry, longer.length, smaller.length, longer)

    // Prepend carry if '1'
    (if (carry2 == 1) {
       carry2.toString
     } else {
       ""
     }) + result2
  }

  private def sumAndCarry(
      currentResult: String,
      currentCarry: Int,
      limit: Int,
      start: Int,
      values: String*
  ): (String, Int) = {
    var i = start
    var resultBuffer = currentResult
    var carryBuffer = currentCarry

    while (i < limit) {
      val binaries = values.map(getDigitFromEnd(_, i))
      val sum = binaries.sum + carryBuffer
      val binarySum = sum % 2
      carryBuffer = sum / 2
      resultBuffer = s"$binarySum$resultBuffer"
      i += 1
    }
    (resultBuffer, carryBuffer)
  }

  private def getDigitFromEnd(s: String, distFromEnd: Int): Int =
    s.charAt(s.length - 1 - distFromEnd).asDigit
}
