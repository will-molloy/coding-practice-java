package com.willmolloy.projecteuler.problems.difficulty5

import scala.annotation.tailrec
import scala.language.postfixOps
import scala.util.boundary
import scala.util.boundary.break

/**
 * 145 is a curious number, as 1! + 4! + 5! = 1 + 24 + 120 = 145.
 *
 * Find the sum of all numbers which are equal to the sum of the factorial of their digits.
 *
 * Note: as 1! = 1 and 2! = 2 are not sums they are not included.
 *
 * Similar to problem 30.
 */
final class P34DigitFactorialsScala extends P34DigitFactorials {

  private val maxOneDigit = factorial(9)

  override def sum(): Long = digitFactorials()

  private def factorial(n: Int): Long = 2 to n product

  @tailrec
  private def digitFactorials(
      digits: Int = 2,
      sum: Long = 0,
      seq: Seq[String] = (0 to 9).map(_.toString)
  ): Long = {
    val maxLengthForCurrentDigits = (digits * maxOneDigit).toString.length
    if (digits > maxLengthForCurrentDigits) {
      sum
    } else {
      // Addition is associative/commutative; f(9664) = f(4669) = f(4696) etc.
      // generator: i = [0 .. 9], j = [i .. 9], k = [j .. 9], l = [k .. 9] ... etc.
      val nextSeq = seq.flatMap(a => (a.last.asDigit to 9) map (a + _.toString))
      // Reverse to put largest digits first
      val valid = nextSeq
        .map(s => sumOfDigitFactorialsThatMatchAPermutation(s.reverse))
        .filter(_.isDefined)
        .map(_.get.toLong)
      digitFactorials(digits + 1, sum + valid.sum, nextSeq)
    }
  }

  private def sumOfDigitFactorialsThatMatchAPermutation(s: String): Option[String] = boundary {
    val digits = s.map(_.asDigit)
    var sum = 0L
    val limit = s.toLong
    for (i <- digits) {
      sum += factorial(i)
      if (sum > limit) {
        break(None)
      }
    }
    s.permutations.find(sum.toString == _)
  }
}
