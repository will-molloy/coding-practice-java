package com.willmolloy.projecteuler.problems.difficulty5

/**
 * If the numbers 1 to 5 are written out in words: one, two, three, four, five, then there are 3 + 3
 * + 5 + 4 + 4 = 19 letters used in total.
 *
 * If all the numbers from 1 to 1000 (one thousand) inclusive were written out in words, how many
 * letters would be used?
 *
 * NOTE: Do not count spaces or hyphens. For example, 342 (three hundred and forty-two) contains 23
 * letters and 115 (one hundred and fifteen) contains 20 letters. The use of "and" when writing out
 * numbers is in compliance with British usage.
 */
final class P17EnglishNumberLetterCountsScala extends P17EnglishNumberLetterCounts {

  override def apply(from: Int, to: Int): Int =
    (from to to).map(toEnglish(_).replaceAll("[-\\s++]", "").length).sum

  def toEnglish(n: Int): String = {
    require(n > 0 && n < 1001)
    val string = n.toString
    val head = string.head.asDigit
    val tail = if (string.length > 1) {
      string.tail.toInt
    } else {
      -1
    }
    n match {
      case 1000 => "one thousand"
      case x if x > 99 =>
        toEnglish(head) + " hundred " + (if (tail > 0) {
                                           " and " + toEnglish(tail)
                                         } else {
                                           ""
                                         })
      case x if x > 19 =>
        (head match {
          case y if y > 5 && y != 8 => toEnglish(head)
          case 8                    => "eigh"
          case 5                    => "fif"
          case 4                    => "for"
          case 3                    => "thir"
          case 2                    => "twen"
        }) + "ty" + (if (tail > 0) {
                       "-" + toEnglish(tail)
                     } else {
                       ""
                     })
      case x if x > 13 && x != 15 && x != 18 => toEnglish(tail) + "teen"
      case x if x > 12 =>
        (x match {
          case 18 => "eigh"
          case 15 => "fif"
          case 13 => "thir"
        }) + "teen"
      case 12 => "twelve"
      case 11 => "eleven"
      case 10 => "ten"
      case 9  => "nine"
      case 8  => "eight"
      case 7  => "seven"
      case 6  => "six"
      case 5  => "five"
      case 4  => "four"
      case 3  => "three"
      case 2  => "two"
      case 1  => "one"
    }
  }
}
