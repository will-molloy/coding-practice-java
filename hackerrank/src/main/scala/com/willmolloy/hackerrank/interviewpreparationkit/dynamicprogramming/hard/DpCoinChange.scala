package com.willmolloy.hackerrank.interviewpreparationkit.dynamicprogramming.hard

/**
 * [[https://www.hackerrank.com/challenges/ctci-coin-change/problem]].
 */
object DpCoinChange {

  def ways(n: Int, coins: Array[Int]): Long = {
    if (n < 0) {
      return 0
    }
    val ways = Array[Long](1) ++ new Array[Long](n) // size (n + 1) => + 1 for zero
    // bottom up
    for (coin <- coins; i <- coin to n) {
      ways(i) += ways(i - coin)
    }
    ways(n)
  }
}
