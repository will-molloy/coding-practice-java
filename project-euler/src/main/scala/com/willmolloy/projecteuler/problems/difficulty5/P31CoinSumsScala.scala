package com.willmolloy.projecteuler.problems.difficulty5

/**
 * In England the currency is made up of pound, £, and pence, p, and there are eight coins in
 * general circulation:
 *
 * 1p, 2p, 5p, 10p, 20p, 50p, £1 (100p) and £2 (200p). It is possible to make £2 in the following
 * way:
 *
 * 1×£1 + 1×50p + 2×20p + 1×5p + 1×2p + 3×1p How many different ways can £2 be made using any number
 * of coins?
 */
final class P31CoinSumsScala {

  private val COINS = Array(1, 2, 5, 10, 20, 50, 100, 200)

  def apply(n: Int): Int = {
    require(n > -1)
    val ways = Array(1) ++ new Array[Int](n)
    COINS foreach (coin => coin to n foreach (i => ways(i) += ways(i - coin)))
    ways(n)
  }
}
