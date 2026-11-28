package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.IntMath.isPrime

/**
 * The arithmetic sequence, 1487, 4817, 8147, in which each of the terms increases by 3330, is
 * unusual in two ways: (i) each of the three terms are prime, and, (ii) each of the 4-digit numbers
 * are permutations of one another.
 *
 * There are no arithmetic sequences made up of three 1-, 2-, or 3-digit primes, exhibiting this
 * property, but there is one other 4-digit increasing sequence.
 *
 * What 12-digit number do you form by concatenating the three terms in this sequence?
 */
final class P49PrimePermutationsScala extends P49PrimePermutations {

  private val specialNumber = 3330

  override def nInSequenceWithPrimePermutationProperty(n: Int): String = {
    val (a, b, c) = apply()(n - 1)
    s"$a$b$c"
  }

  def apply(): Seq[(Int, Int, Int)] = {
    (1000 to 9999)
      .filter(isPrime)
      .map(i => (i, i + specialNumber, i + specialNumber * 2))
      .filter { case (a, b, c) =>
        a.toString.sorted == b.toString.sorted &&
        a.toString.sorted == c.toString.sorted &&
        isPrime(b) &&
        isPrime(c)
      }
  }
}
