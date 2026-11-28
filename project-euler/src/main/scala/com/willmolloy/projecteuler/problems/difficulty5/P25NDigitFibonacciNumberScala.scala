package com.willmolloy.projecteuler.problems.difficulty5

import scala.annotation.tailrec
import scala.math.BigInt

/**
 * What is the index of the first term in the Fibonacci sequence to contain 1000 digits?
 */
final class P25NDigitFibonacciNumberScala extends P25NDigitFibonacciNumber {

  override def fibIndex(digits: Int): Int = fibIndexScala(digits)

  @tailrec
  private def fibIndexScala(digits: Int, a: BigInt = 1, b: BigInt = 0, index: Int = 1): Int = {
    if (a.toString.length == digits) {
      index
    } else {
      fibIndexScala(digits, a + b, a, index + 1)
    }
  }
}
