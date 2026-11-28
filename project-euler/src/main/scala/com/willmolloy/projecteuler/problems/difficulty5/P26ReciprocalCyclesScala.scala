package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.IntMath.*

import scala.annotation.tailrec

/**
 * A unit fraction contains 1 in the numerator. The decimal representation of the unit fractions
 * with denominators 2 to 10 are given:
 *
 * 1/2 = 0.5 1/3 = 0.(3) 1/4 = 0.25 1/5 = 0.2 1/6 = 0.1(6) 1/7 = 0.(142857) 1/8 = 0.125 1/9 = 0.(1)
 * 1/10 = 0.1 Where 0.1(6) means 0.166666..., and has a 1-digit recurring cycle. It can be seen that
 * 1/7 has a 6-digit recurring cycle.
 *
 * Find the value of d < 1000 for which 1/d contains the longest recurring cycle in its decimal
 * fraction part.
 */
final class P26ReciprocalCyclesScala extends P26ReciprocalCycles {

  // only primes cause repeating decimals (except 2,5 which are factors of the base (10))
  override def apply(limit: Int): Int =
    (3 until limit by 2 filter isPrime) maxBy (reciprocalCycleLength(_))

  @tailrec
  def reciprocalCycleLength(
      denominator: Int,
      numerator: Int = 1,
      pairs: Array[(Int, Int)] = Array()
  ): Int = {
    val pair = (numerator, denominator)
    if (numerator == 0) {
      0
    } else if (pairs.contains(pair)) {
      pairs.length - pairs.indexOf(pair)
    } else {
      reciprocalCycleLength(denominator, (numerator * 10) % denominator, pairs ++ Array(pair))
    }
  }
}
