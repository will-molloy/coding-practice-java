package com.willmolloy.projecteuler.problems.difficulty5

import scala.language.postfixOps

/**
 * The nth term of the sequence of triangle numbers is given by, tn = ½n(n+1); so the first ten
 * triangle numbers are:
 *
 * 1, 3, 6, 10, 15, 21, 28, 36, 45, 55, ...
 *
 * By converting each letter in a word to a number corresponding to its alphabetical position and
 * adding these values we form a word value. For example, the word value for SKY is 19 + 11 + 25 =
 * 55 = t10. If the word value is a triangle number then we shall call the word a triangle word.
 *
 * Using words.txt (right click and 'Save Link/Target As...'), a 16K text file containing nearly
 * two-thousand common English words, how many are triangle words?
 */
final class P42CodedTriangleNumbersScala extends P42CodedTriangleNumbers {

  override def countTriangleWords(words: String*): Long = apply(words)

  def apply(words: Seq[String]): Int = words map score count (inverseTriangle(_) isValidInt)

  // t.n = n/2(n+1), then t-1.n = (-1 + sqrt(1-4*1*-2t)/2
  def inverseTriangle(t: Int): Double = (-1 + math.sqrt(1 + 8 * t)) / 2

  def score(s: String): Int = s.map(_.toUpper - 'A' + 1).sum
}
