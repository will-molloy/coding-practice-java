package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.LongMath.*

/**
 * The prime factors of 13195 are 5, 7, 13 and 29.
 *
 * What is the largest prime factor of the number 600851475143 ?
 */
final class P3LargestPrimeFactorScala extends P3LargestPrimeFactor {

  override def apply(n: Long): Long = largestPrimeFactor(n).get.toLong

  private def largestPrimeFactor(of: Long): Option[Int] =
    Iterator.from(Math.sqrt(of.toDouble).toInt, -1).find(p => of % p == 0 && isPrime(p))
}
