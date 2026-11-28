package com.willmolloy.hackerrank.interviewpreparationkit.recursionbacktracking.easy

import scala.annotation.tailrec

final class RecursionFibonacciNumbersScala extends RecursionFibonacciNumbers {

  override def fibonacci(n: Int): Int = {
    require(n > -1)
    fib2(n)
  }

  @tailrec
  private def fib2(n: Int, a: Int = 1, b: Int = 0): Int = n match {
    case 0 => b
    case 1 => a
    case _ => fib2(n - 1, a + b, a)
  }
}
