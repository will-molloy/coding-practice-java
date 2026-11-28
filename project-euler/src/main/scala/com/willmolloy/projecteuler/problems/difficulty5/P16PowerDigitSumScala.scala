package com.willmolloy.projecteuler.problems.difficulty5

/**
 * 215 = 32768 and the sum of its digits is 3 + 2 + 7 + 6 + 8 = 26.
 *
 * What is the sum of the digits of the number 21000?
 */
final class P16PowerDigitSumScala extends P16PowerDigitSum {

  override def apply(base: Int, exp: Int): Int = powerDigitSum(base, exp).toInt

  private def powerDigitSum(base: Int, exp: Int): Long =
    BigInt(base).pow(exp).toString().map(_.asDigit).sum
}
