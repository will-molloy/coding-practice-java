package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.LongMath.isPrime

/**
 * The prime 41, can be written as the sum of six consecutive primes:
 *
 * 41 = 2 + 3 + 5 + 7 + 11 + 13 This is the longest sum of consecutive primes that adds to a prime
 * below one-hundred.
 *
 * The longest sum of consecutive primes below one-thousand that adds to a prime, contains 21 terms,
 * and is equal to 953.
 *
 * Which prime, below one-million, can be written as the sum of the most consecutive primes?
 */
final class P50ConsecutivePrimeSumScala extends P50ConsecutivePrimeSum {

  override def longestConsecutivePrimeSumPrimeResultBelow(limit: Int): Int = apply(limit).toInt

  def apply(n: Long): Long = {
    require(n > 2)
    val primes = (2L to n) filter isPrime
    var best = (2L, 1L)
    for (i <- primes.indices) {
      var current = (0L, 0L)
      for (j <- i until primes.length if n > current._1) {
        if (current._2 > best._2 && isPrime(current._1)) {
          best = current
        }
        current = (current._1 + primes(j), current._2 + 1)
      }
    }
    best._1
  }
}
