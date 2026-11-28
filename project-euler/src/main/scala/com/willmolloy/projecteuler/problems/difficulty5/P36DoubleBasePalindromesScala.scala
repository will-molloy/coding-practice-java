package com.willmolloy.projecteuler.problems.difficulty5

import scala.language.postfixOps

/**
 * The decimal number, 585 = 10010010012 (binary), is palindromic in both bases.
 *
 * Find the sum of all numbers, less than one million, which are palindromic in base 10 and base 2.
 *
 * (Please note that the palindromic number, in either base, may not include leading zeros.)
 */
final class P36DoubleBasePalindromesScala extends P36DoubleBasePalindromes {

  override def doubleBasePalindromeSum(limit: Int): Int = apply(limit)

  def apply(limit: Int): Int = 1 to limit filter isPalindromeBase10And2 sum

  def isPalindromeBase10And2(n: Int): Boolean = {
    val decimal = n.toString
    if (decimal == decimal.reverse) {
      val binary = n.toBinaryString
      binary == binary.reverse
    } else {
      false
    }
  }
}
