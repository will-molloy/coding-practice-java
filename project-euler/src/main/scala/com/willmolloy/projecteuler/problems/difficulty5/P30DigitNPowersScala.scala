package com.willmolloy.projecteuler.problems.difficulty5

import com.willmolloy.projecteuler.common.Maths.digitLength

import scala.annotation.tailrec
import scala.language.postfixOps
import scala.util.boundary
import scala.util.boundary.break

/**
 * Surprisingly there are only three numbers that can be written as the sum of fourth powers of
 * their digits:
 *
 * 1634 = 14 + 64 + 34 + 44 8208 = 84 + 24 + 04 + 84 9474 = 94 + 44 + 74 + 44
 *
 * As 1 = 14 is not a sum it is not included.
 *
 * The sum of these numbers is 1634 + 8208 + 9474 = 19316.
 *
 * Find the sum of all the numbers that can be written as the sum of fifth powers of their digits.
 */
final class P30DigitNPowersScala extends P30DigitNPowers {

  override def apply(exp: Int): Long = {
    val maxOneDigit = math.pow(9, exp).toLong
    digitPowers(exp, maxOneDigit)
  }

  @tailrec
  private def digitPowers(
      exp: Int,
      maxOneDigit: Long,
      digits: Int = 2,
      sum: Long = 0,
      seq: Seq[String] = (0 to 9).map(_.toString)
  ): Long = {
    if (digits > digitLength(maxOneDigit * digits)) {
      sum
    } else {
      // Addition is associative/commutative; f(9664) = f(4669) = f(4696) etc.
      // generator: i = [0 .. 9], j = [i .. 9], k = [j .. 9], l = [k .. 9] ... etc.
      val nextSeq = seq.flatMap(a => (a.last.asDigit to 9) map (a + _.toString))
      // Reverse to put largest digits first
      val valid = nextSeq
        .map(s => sumOfDigitPowersThatMatchAPermutation(s.reverse, exp))
        .filter(_.isDefined)
        .map(_.get.toLong)
      digitPowers(exp, maxOneDigit, digits + 1, sum + valid.sum, nextSeq)
    }
  }

  private def sumOfDigitPowersThatMatchAPermutation(s: String, exp: Int): Option[String] =
    boundary {
      val digits = s.map(_.asDigit)
      var sum = 0L
      val limit = s.toLong
      for (i <- digits) {
        sum += math.pow(i, exp).toLong
        if (sum > limit) {
          break(None)
        }
      }
      s.permutations.find(sum.toString == _)
    }
}
