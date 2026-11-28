package com.willmolloy.hackerrank.interviewpreparationkit.recursionbacktracking.medium

import scala.annotation.tailrec

final class RecursionDavisStaircaseScala extends RecursionDavisStaircase {

  override def stepPerms(n: Int): Int = {
    require(n >= 0)
    if (n == 0) 1 else fib3(n)
  }

  @tailrec
  private def fib3(n: Int, a: Int = 1, b: Int = 1, c: Int = 0): Int = n match {
    case 1 => a
    case _ => fib3(n - 1, a + b + c, a, b)
  }
}
