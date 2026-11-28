package com.willmolloy.projecteuler.problems.difficulty5

import scala.annotation.tailrec

/**
 * Starting with the number 1 and moving to the right in a clockwise direction a 5 by 5 spiral is
 * formed as follows:
 *
 * {{{
 * 21 22 23 24 25
 * 20  7  8  9 10
 * 19  6  1  2 11
 * 18  5  4  3 12
 * 17 16 15 14 13
 * }}}
 *
 * It can be verified that the sum of the numbers on the diagonals is 101.
 *
 * What is the sum of the numbers on the diagonals in a 1001 by 1001 spiral formed in the same way?
 */
final class P28NumberSpiralDiagonalsScala extends P28NumberSpiralDiagonals {

  override def sumDiagonals(n: Int): Int = sumDiagonalsScala(n)

  @tailrec
  private def sumDiagonalsScala(n: Int, totalSum: Int = 0): Int = {
    require(n % 2 == 1)
    if (n == 1) {
      totalSum + n
    } else {
      val next = n - 2
      val nextSquare = next * next
      val square = n * n
      val diff = square - nextSquare
      val thisSum = 3 * (nextSquare + diff / 2) + square
      sumDiagonalsScala(next, thisSum + totalSum)
    }
  }
}
