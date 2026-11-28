package com.willmolloy.leetcode.problemset.algorithms.hard

import scala.jdk.CollectionConverters.*

/**
 * Created by Will on 19/02/2019
 *
 * Description:
 *
 * Runtime: O(n) possible
 *
 * External links: https://leetcode.com/problems/substring-with-concatenation-of-all-words/
 */
final class P30SubstringWithConcatenationOfAllWordsScala
    extends P30SubstringWithConcatenationOfAllWords {

  import scala.collection.mutable

  override def findSubstring(s: String, words: Array[String]): java.util.List[Integer] =
    findSubstringScala(s, words).map(Int.box).asJava

  // TODO O(n) solution (TIMES OUT)

  private def findSubstringScala(s: String, words: Array[String]): List[Int] = {
    if (words.isEmpty || s.isEmpty) {
      return List.empty
    }
    val result = mutable.Set[Int]()
    val wordLength = words.head.length
    val concatWordLength = wordLength * words.length

    // Check all starting positions (O(n ^ 2))
    for (i <- 0 to s.length - concatWordLength) {
      var wordsBuffer = words.toBuffer
      for (j <- i.to(s.length - wordLength, wordLength)) {
        val nextWord = s.substring(j, j + wordLength)
        if (wordsBuffer.contains(nextWord)) {
          wordsBuffer -= nextWord
          if (wordsBuffer.isEmpty) {
            result += (j + wordLength) - concatWordLength
            // recreate check, maybe multiple answers
            wordsBuffer = words.toBuffer
          }
        } else {
          // reset check since invalid word was found
          wordsBuffer = words.toBuffer
        }
      }
    }
    result.toList
  }
}
