package com.willmolloy.leetcode.problemset.algorithms.easy

import scala.annotation.tailrec

/**
 * Created by Will on 25/01/2019
 *
 * Description: 1 is read off as "one 1" or 11. ETC. Given an integer n where 1 ≤ n ≤ 30, generate
 * the nth term of the count-and-say sequence.
 *
 * Runtime: O(n)
 *
 * External links: https://leetcode.com/problems/count-and-say/
 */
final class P38CountAndSayScala extends P38CountAndSay {

  override def countAndSay(n: Int): String = {
    Iterator.iterate("1")(countAndSay).take(n).toSeq.last
  }

  private def countAndSay(s: String): String = {
    // create char groups
    val charGroups = sliceEqual(s.toList)

    // 'count and say'
    charGroups.map(group => s"${group.size}${group.head}").mkString
  }

  @tailrec
  private def sliceEqual[A](seq: Seq[A], groupedSegments: Seq[Seq[A]] = Seq()): Seq[Seq[A]] =
    seq match {
      // base case
      case Nil => groupedSegments

      // span: put elements into one sequence until hits 'false'
      // (partition is similar, but doesn't stop at first 'false')
      // In this case, keep taking elements that match the head
      case head :: _ =>
        val (segment, tail) = seq.span(head == _)
        sliceEqual(tail, groupedSegments :+ segment)
    }
}
