package com.willmolloy.leetcode.problemset.algorithms.easy

/**
 * Created by Will on 19/01/2019
 *
 * Description: Write a function to find the longest common prefix string amongst an array of
 * strings.
 *
 * Runtime: O(n) (n = number of characters), can improve to O(n log e) with binary search (e = e
 * equal strings)
 *
 * External links: https://leetcode.com/problems/longest-common-prefix/
 */
final class P14LongestCommonPrefixScala extends P14LongestCommonPrefix {

  override def longestCommonPrefix(strings: Array[String]): String = {
    if (strings == null || strings.isEmpty) {
      return ""
    }

    // Use first word as basis
    val firstWord = strings.head

    // Build prefix from firstWord letter by letter, stop once any word fails to match
    (0 until firstWord.length)
      .takeWhile(i => {
        val letter = firstWord.charAt(i)
        strings.forall(s => s.length > i && s.charAt(i).equals(letter))
      })
      .map(i => firstWord.charAt(i).toString)
      .mkString
  }
}
