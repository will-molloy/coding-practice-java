package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.IntMath.isPrime

import scala.language.postfixOps

/**
 * Euler discovered the remarkable quadratic formula:
 *
 * n2+n+41 It turns out that the formula will produce 40 primes for the consecutive integer values
 * 0≤n≤39. However, when n=40,402+40+41=40(40+1)+41 is divisible by 41, and certainly when
 * n=41,412+41+41 is clearly divisible by 41.
 *
 * The incredible formula n2−79n+1601 was discovered, which produces 80 primes for the consecutive
 * values 0≤n≤79. The product of the coefficients, −79 and 1601, is −126479.
 *
 * Considering quadratics of the form:
 *
 * n2+an+b, where |a|<1000 and |b|≤1000
 *
 * Find the product of the coefficients, a and b, for the quadratic expression that produces the
 * maximum number of primes for consecutive values of n, starting with n=0.
 */
final class P27QuadraticPrimesScala extends P27QuadraticPrimes {

  // consecutive primes, i.e. n = 0 until x, where f(x) is not prime.
  override def apply(aLimit: Int, bLimit: Int): Int = {
    val bRange = 0 to bLimit filter isPrime // b must be prime (for n = 0)
    val aLimitOdd = if (aLimit % 2 == 0) {
      aLimit - 1
    } else {
      aLimit
    }
    val aRange = -aLimitOdd to aLimitOdd by 2 // then a must be odd (for n = 1)
    val (a, b) = aRange flatMap (a => bRange.map(b => a -> b)) maxBy primeSeqLength
    a * b
  }

  def primeSeqLength(ab: (Int, Int)): Int =
    Iterator.from(0) map (quadratic(_, ab)) takeWhile (q => q > 1 && isPrime(q)) length

  def quadratic(n: Int, ab: (Int, Int)): Int = n * n + ab._1 * n + ab._2
}
