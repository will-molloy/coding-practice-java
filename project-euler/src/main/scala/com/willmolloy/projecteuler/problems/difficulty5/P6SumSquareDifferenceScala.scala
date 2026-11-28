package com.willmolloy.projecteuler.problems.difficulty5

import scala.language.postfixOps

/**
 * The sum of the squares of the first ten natural numbers is, 12 + 22 + ... + 102 = 385
 *
 * The square of the sum of the first ten natural numbers is, (1 + 2 + ... + 10)2 = 552 = 3025
 *
 * Hence the difference between the sum of the squares of the first ten natural numbers and the
 * square of the sum is 3025 − 385 = 2640.
 *
 * Find the difference between the sum of the squares of the first one hundred natural numbers and
 * the square of the sum.
 */
final class P6SumSquareDifferenceScala extends P6SumSquareDifference {

  override def apply(n: Int): Int = {
    val sumOfSquares = (1 to n) map (n => n * n) sum
    val sum = (n + 1) * n / 2
    val squareOfSum = sum * sum
    squareOfSum - sumOfSquares
  }
}
