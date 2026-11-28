package com.willmolloy.projecteuler.problems.difficulty5

/**
 * If p is the perimeter of a right angle triangle with integral length sides, {a,b,c}, there are
 * exactly three solutions for p = 120.
 *
 * {20,48,52}, {24,45,51}, {30,40,50}
 *
 * For which value of p ≤ 1000, is the number of solutions maximised?
 *
 * Similar to problem 9.
 */
final class P39IntegerRightTrianglesScala extends P39IntegerRightTriangles {

  override def perimeterWithMaxNumberOfSolutions(limit: Int): Int = apply(limit)

  override def numberOfSolutions(perimeter: Int): Int = numSolutions(perimeter)

  def apply(limit: Int): Int = 3 to limit maxBy numSolutions

  def numSolutions(n: Int): Int = {
    var solutions = 0
    for (a <- 1 to n - 2; b <- a + 1 until n - a) {
      val c = n - a - b
      if (a * a + b * b == c * c) {
        solutions += 1
      }
    }
    solutions
  }
}
