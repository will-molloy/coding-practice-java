package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.LongMath.isPrime
import com.willmolloy.projecteuler.common.Maths.digitLength

import scala.annotation.tailrec
import scala.language.postfixOps

/**
 * The number 3797 has an interesting property. Being prime itself, it is possible to continuously
 * remove digits from left to right, and remain prime at each stage: 3797, 797, 97, and 7. Similarly
 * we can work from right to left: 3797, 379, 37, and 3.
 *
 * Find the sum of the only eleven primes that are both truncatable from left to right and right to
 * left.
 *
 * NOTE: 2, 3, 5, and 7 are not considered to be truncatable primes.
 */
final class P37TruncatablePrimesScala extends P37TruncatablePrimes {

  private val digits =
    Seq(2L) ++ (1L to 9 by 2) // appending evens (other than 2) won't result in any prime

  override def truncatablePrimesSum(): Long =
    (truncate(buildLeft) intersect truncate(buildRight)) sum

  // Iterate until no primes are built for the current digit length (impossible for any more truncatable primes)
  // Not including first iteration of primes (2, 3, 5, 7)
  @tailrec
  def truncate(
      build: Long => Seq[Long],
      primes: Seq[Long] = digits filter isPrime,
      res: Seq[Long] = Seq()
  ): Set[Long] = {
    val newPrimes = primes flatMap build filter isPrime
    val newRes = res ++ newPrimes
    if (newPrimes.isEmpty) {
      newRes.toSet
    } else {
      truncate(build, newPrimes, newRes)
    }
  }

  def buildLeft(oldPrime: Long): Seq[Long] = {
    digits map (oldPrime + math.pow(10, digitLength(oldPrime)).toInt * _)
  }

  def buildRight(oldPrime: Long): Seq[Long] = {
    digits map (oldPrime * 10 + _)
  }
}
