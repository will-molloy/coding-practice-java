package com.willmolloy.projecteuler.problems.difficulty5

/**
 * A palindromic number reads the same both ways. The largest palindrome made from the product of
 * two 2-digit numbers is 9009 = 91 × 99.
 *
 * Find the largest palindrome made from the product of two 3-digit numbers.
 */
final class P4LargestPalindromeProductScala extends P4LargestPalindromeProduct {

  override def apply(ofDigits: Int): Long = {
    val start = math.pow(10, ofDigits).toInt - 1
    val end = math.pow(10, ofDigits - 1).toInt
    val range = start to end by -1
    range
      .flatMap(a => range.map(b => (a, b)))
      .map { case (a, b) => a * b }
      .filter(n => isPalindrome(n.toString))
      .max
  }

  private def isPalindrome(n: String): Boolean =
    (0 to n.length / 2) forall (i => n(i) == n(n.length - 1 - i))
}
