package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.IntMath

import scala.annotation.tailrec

/**
 * By listing the first six prime numbers: 2, 3, 5, 7, 11, and 13, we can see that the 6th prime is
 * 13.
 *
 * What is the 10 001st prime number?
 */
final class P7NthPrimeScala extends P7NthPrime {

  override def apply(n: Int): Int = {
    nthPrime(n)
  }

  @tailrec
  private def nthPrime(n: Int, nextNum: Int = 3, currPrime: Int = 2, count: Int = 1): Int = {
    if (n == count) {
      currPrime
    } else {
      val isPrime = IntMath.isPrime(nextNum)
      nthPrime(
        n,
        nextNum + 2,
        if (isPrime) {
          nextNum
        } else {
          currPrime
        },
        if (isPrime) {
          count + 1
        } else {
          count
        }
      )
    }
  }
}
