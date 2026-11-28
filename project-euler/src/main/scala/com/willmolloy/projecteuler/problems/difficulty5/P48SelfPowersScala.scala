package com.willmolloy.projecteuler.problems.difficulty5

/**
 * The series, 11 + 22 + 33 + ... + 1010 = 10405071317.
 *
 * Find the last ten digits of the series, 11 + 22 + 33 + ... + 10001000.
 */
final class P48SelfPowersScala extends P48SelfPowers {

  override def lastDigitsOfSelfPowersSumSeries(limit: Int, lastDigits: Int): String =
    apply(limit, lastDigits).toString

  def apply(limit: Int, lastDigits: Int = -1): Long = {
    val stringSum = (1 to limit map (i => BigInt(i).pow(i))).sum.toString
    (if (lastDigits > 0) {
       stringSum.takeRight(lastDigits)
     } else {
       stringSum
     }).toLong
  }
}
