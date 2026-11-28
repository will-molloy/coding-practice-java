package com.willmolloy.projecteuler.problems.difficulty5

import scala.language.postfixOps

/**
 * If we list all the natural numbers below 10 that are multiples of 3 or 5, we get 3, 5, 6 and 9.
 * The sum of these multiples is 23. Find the sum of all the multiples of 3 or 5 below 1000.
 */
final class P1MultiplesOf3And5Scala extends P1MultiplesOf3And5 {

  override def solve(limit: Int): Integer = apply(limit)

  private def apply(below: Int): Int = (1 until below) filter (n => n % 5 == 0 || n % 3 == 0) sum
}
