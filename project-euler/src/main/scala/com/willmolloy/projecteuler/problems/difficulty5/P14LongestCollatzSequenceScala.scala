package com.willmolloy.projecteuler.problems.difficulty5

import scala.collection.mutable

/**
 * The following iterative sequence is defined for the set of positive integers:
 *
 * n → n/2 (n is even) n → 3n + 1 (n is odd)
 *
 * Using the rule above and starting with 13, we generate the following sequence:
 *
 * 13 → 40 → 20 → 10 → 5 → 16 → 8 → 4 → 2 → 1 It can be seen that this sequence (starting at 13 and
 * finishing at 1) contains 10 terms. Although it has not been proved yet (Collatz Problem), it is
 * thought that all starting numbers finish at 1.
 *
 * Which starting number, under one million, produces the longest chain?
 *
 * NOTE: Once the chain starts the terms are allowed to go above one million.
 */
final class P14LongestCollatzSequenceScala extends P14LongestCollatzSequence {

  override def apply(startingBelow: Long): Long = longestCollatzSequence(startingBelow)

  private def longestCollatzSequence(n: Long): Long =
    ((1L to n) map (n => n -> collatzSequenceLength(n)) maxBy (_._2))._1

  private val cache = mutable.HashMap[Long, Long]()

  private def collatzSequenceLength(n: Long): Long =
    cache.get(n) match {
      case Some(length) => length
      case None =>
        val length = if (n == 1) 0L else 1 + collatzSequenceLength(nextInSequence(n))
        cache.put(n, length)
        length
    }

  private def nextInSequence(n: Long): Long = if (n % 2 == 0) {
    n / 2
  } else {
    n * 3 + 1
  }
}
