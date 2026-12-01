package com.willmolloy.leetcode.problemset.algorithms.medium

import scala.annotation.tailrec
import scala.jdk.CollectionConverters.*

/**
 * Created by Will on 27/01/2019
 *
 * Description: Given a string containing digits from 2-9 inclusive, return all possible letter
 * combinations that the number could represent.
 *
 * Runtime: O(n ^ n) ???
 *
 * External links: https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 */
final class P17LetterCombinationsOfAPhoneNumberScala extends P17LetterCombinationsOfAPhoneNumber {

  private val map = Map(
    '2' -> Array("a", "b", "c"),
    '3' -> Array("d", "e", "f"),
    '4' -> Array("g", "h", "i"),
    '5' -> Array("j", "k", "l"),
    '6' -> Array("m", "n", "o"),
    '7' -> Array("p", "q", "r", "s"),
    '8' -> Array("t", "u", "v"),
    '9' -> Array("w", "x", "y", "z")
  )

  override def letterCombinations(digits: String): java.util.List[String] = {
    if (digits == null || digits.isEmpty) {
      return java.util.Collections.emptyList()
    }

    val letters = digits.map(map(_))
    combine(letters).toList.asJava
  }

  // Recursively combine 'letters' with cross product
  @tailrec
  private def combine(
      letters: Seq[Array[String]],
      combinedLetters: Seq[String] = Seq.empty
  ): Seq[String] =
    letters match {
      case Nil => combinedLetters
      case _ =>
        combinedLetters match {
          case Nil => combine(letters.tail, letters.head.toIndexedSeq)
          case _   => combine(letters.tail, cross(combinedLetters, letters.head.toIndexedSeq))
        }
    }

  private def cross(seqA: Seq[String], seqB: Seq[String]): Seq[String] =
    seqA.flatMap(a => seqB.map(b => a + b))
}
