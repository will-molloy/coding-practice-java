package com.willmolloy.projecteuler.problems.difficulty5

import java.util.OptionalInt

/**
 * 2520 is the smallest number that can be divided by each of the numbers from 1 to 10 without any
 * remainder.
 *
 * What is the smallest positive number that is evenly divisible by all of the numbers from 1 to 20?
 */
final class P5SmallestMultipleScala extends P5SmallestMultiple {

  override def apply(from: Int, to: Int): OptionalInt =
    smallestMultiple(from, to).fold(OptionalInt.empty())(OptionalInt.of)

  private def smallestMultiple(from: Int = 1, to: Int): Option[Int] =
    Iterator.from(to) find (n => (from to to) forall (n % _ == 0))
}
