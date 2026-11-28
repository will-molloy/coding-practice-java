package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.IntMath.isPrime
import com.willmolloy.projecteuler.common.Maths.nextPrime

import scala.collection.mutable
import scala.util.boundary
import scala.util.boundary.break

/**
 * It was proposed by Christian Goldbach that every odd composite number can be written as the sum
 * of a prime and twice a square.
 *
 * {{{
 * 9 = 7 + 2×12
 * 15 = 7 + 2×22
 * 21 = 3 + 2×32
 * 25 = 7 + 2×32
 * 27 = 19 + 2×22
 * 33 = 31 + 2×12
 * }}}
 *
 * It turns out that the conjecture was false.
 *
 * What is the smallest odd composite that cannot be written as the sum of a prime and twice a
 * square?
 */
final class P46GoldbachsOtherConjectureScala extends P46GoldbachsOtherConjecture {

  private val primeBuffer = mutable.ArrayBuffer[Int](2)

  override def firstOddCompositeNotSumOfPrimeAndTwiceASquare(): Int = apply().get

  def apply(): Option[Int] = {
    Iterator.from(9, 2).filterNot(isPrime).find(notSumOfPrimeAndTwiceASquare)
  }

  private def notSumOfPrimeAndTwiceASquare(n: Int): Boolean = boundary {
    var p = 0
    while (primeBuffer(p) < n) {
      if (p >= primeBuffer.length - 1) {
        primeBuffer += nextPrime(primeBuffer.last)
      }
      val subbedPrime = n - primeBuffer(p)
      val divTwo = subbedPrime / 2
      val sqrt = math.sqrt(divTwo)
      if (sqrt.isValidInt) {
        break(false)
      }
      p += 1
    }
    true
  }
}
