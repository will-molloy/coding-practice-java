package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.LongMath.isPrime

import scala.language.postfixOps

/**
 * The sum of the primes below 10 is 2 + 3 + 5 + 7 = 17.
 *
 * Find the sum of all the primes below two million.
 */
final class P10SummationOfPrimesScala extends P10SummationOfPrimes {

  override def apply(below: Int): Long = summationOfPrimes(below)

  private def summationOfPrimes(below: Long): Long = (2L until below) filter isPrime sum
}
