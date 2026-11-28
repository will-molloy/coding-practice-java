package com.willmolloy.hackerrank.interviewpreparationkit.stringmanipulation.easy

final class MakingAnagramsScala extends MakingAnagrams {

  override def makeAnagram(a: String, b: String): Int = {
    val countChars = (s: String) => s.groupBy(identity).view.mapValues(_.length).toMap
    val aCharCounts = countChars(a)
    val bCharCounts = countChars(b)
    (('a' to 'z') map (c =>
      Math.abs(aCharCounts.getOrElse(c, 0) - bCharCounts.getOrElse(c, 0))
    )).sum
  }
}
