package com.willmolloy.projecteuler.problems.difficulty5

/**
 * The fraction 49/98 is a curious fraction, as an inexperienced mathematician in attempting to
 * simplify it may incorrectly believe that 49/98 = 4/8, which is correct, is obtained by cancelling
 * the 9s.
 *
 * We shall consider fractions like, 30/50 = 3/5, to be trivial examples.
 *
 * There are exactly four non-trivial examples of this type of fraction, less than one in value, and
 * containing two digits in the numerator and denominator.
 *
 * If the product of these four fractions is given in its lowest common terms, find the value of the
 * denominator.
 */
final class P33DigitCancellingFractionsScala extends P33DigitCancellingFractions {

  override def solve(): Int = {
    val nonTrivialRange = 10 to 99 filter (_ % 10 != 0)
    val allFractions =
      nonTrivialRange flatMap (a => nonTrivialRange withFilter (a < _) map ((a, _)))
    val digitCancellingFractions =
      (allFractions filter isDigitCancelling).ensuring(_.length == 4)
    denominatorOfReducedProduct(digitCancellingFractions)
  }

  def isDigitCancelling(ab: (Int, Int)): Boolean = {
    val aString = ab._1.toString
    val bString = ab._2.toString
    val fraction = ab._1.toDouble / ab._2
    val bothContain = '1' to '9' filter (x => aString.exists(x == _) && bString.exists(x == _))
    bothContain exists (x => {
      val validAs = extractAllWithout(aString, x) map (_.toDouble)
      val validBs = extractAllWithout(bString, x)
      validAs.exists(a => validBs.exists(a / _ == fraction))
    })
  }

  def extractAllWithout(s: String, c: Char): Seq[Int] = {
    val count = s.count(c == _)
    0 until count map (i =>
      (if (s.charAt(i) == c) {
         s.charAt((i + 1) % s.length)
       } else {
         s.charAt(i)
       }).asDigit
    )
  }

  def denominatorOfReducedProduct(fractions: Seq[(Int, Int)]): Int = {
    val product = fractions.reduce((a, b) => (a._1 * b._1, a._2 * b._2))
    (denominatorOfSimplified(_, _)).tupled(product)
  }

  def denominatorOfSimplified(n: Int, d: Int): Int = {
    val gcd = BigInt(n).gcd(d).toInt
    d / gcd
  }
}
