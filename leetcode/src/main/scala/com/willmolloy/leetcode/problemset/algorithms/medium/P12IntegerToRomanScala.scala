package com.willmolloy.leetcode.problemset.algorithms.medium

/**
 * Created by Will on 24/01/2019
 *
 * Description: Convert integers to roman numerals.
 *
 * Runtime: O(n) Def longer with larger n; but e.g. intToRoman(1) is same runtime as intToRoman(M)
 *
 * External links: https://leetcode.com/problems/integer-to-roman/
 */
final class P12IntegerToRomanScala extends P12IntegerToRoman {

  private val symbols = Map(
    1 -> "I",
    5 -> "V",
    10 -> "X",
    50 -> "L",
    100 -> "C",
    500 -> "D",
    1000 -> "M",
    // special cases
    4 -> "IV",
    9 -> "IX",
    40 -> "XL",
    90 -> "XC",
    400 -> "CD",
    900 -> "CM"
  )

  override def intToRoman(num: Int): String = {
    // Always take the maximum possible value from the set of symbols
    val differences =
      Iterator.iterate(num)(i => i - symbols.keys.filter(_ <= i).max).takeWhile(_ != 0).toSeq

    // Extract int values from differences
    // E.g. num = 58; (58, 8, 3, 2, 1) => (50, 5, 1, 1, 1)
    val intValues = differences.zipWithIndex.map { case (_, i) =>
      if (i < differences.length - 1) {
        differences(i) - differences(i + 1)
      } else {
        differences(i)
      }
    }

    // Can now map to roman numerals
    intValues.map(symbols(_)).mkString
  }
}
