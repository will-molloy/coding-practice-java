package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.IntMath.isPrime
import com.willmolloy.projecteuler.common.Maths.nextPrime

import scala.collection.mutable

/**
 * The first two consecutive numbers to have two distinct prime factors are:
 *
 * {{{
 * 14 = 2 × 7
 * 15 = 3 × 5
 * }}}
 *
 * The first three consecutive numbers to have three distinct prime factors are:
 *
 * {{{
 * 644 = 2² × 7 × 23
 * 645 = 3 × 5 × 43
 * 646 = 2 × 17 × 19.
 * }}}
 *
 * Find the first four consecutive integers to have four distinct prime factors each. What is the
 * first of these numbers?
 */
final class P47DistinctPrimeFactorsScala extends P47DistinctPrimeFactors {

  private val primeBuffer = mutable.ArrayBuffer[Int](2)

  override def firstOfSetWithSizeNAndNDistinctConsecutivePrimeFactors(n: Int): Int = apply(n).get

  def apply(factors: Int): Option[Int] = {
    var count = 0
    Iterator
      .from(1)
      .find(n => {
        if (!isPrime(n) && primeFactors(n).size == factors) {
          count += 1
        } else {
          count = 0
        }
        count == factors
      })
      .map(_ - factors + 1)
  }

  // Keep dividing by current prime while n is divisible by it
  // Otherwise move onto next prime
  def primeFactors(i: Int): Set[Int] = {
    val buffer = mutable.ArrayBuffer[Int]()
    var count = 0
    var n = i
    var p = 0
    while (n != 1) {
      if (p >= primeBuffer.length) {
        primeBuffer += nextPrime(primeBuffer.last)
      }
      if (n % primeBuffer(p) == 0) {
        n /= primeBuffer(p)
        buffer += p
        count += 1
      } else {
        p += 1
      }
    }
    buffer.toSet
  }
}
