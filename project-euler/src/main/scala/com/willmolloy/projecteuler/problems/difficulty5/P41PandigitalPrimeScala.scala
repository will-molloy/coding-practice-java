package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.IntMath.isPrime

/**
 * We shall say that an n-digit number is pandigital if it makes use of all the digits 1 to n
 * exactly once. For example, 2143 is a 4-digit pandigital and is also prime.
 *
 * What is the largest n-digit pandigital prime that exists?
 */
final class P41PandigitalPrimeScala extends P41PandigitalPrime {

  override def largestPandigitalPrime(): Int = apply(9)

  def apply(maxDigits: Int): Int = {
    require(maxDigits > 3 && maxDigits < 10)
    (4 to maxDigits).flatMap(n => (1 to n).mkString.permutations.map(_.toInt).filter(isPrime)).max
  }
}
