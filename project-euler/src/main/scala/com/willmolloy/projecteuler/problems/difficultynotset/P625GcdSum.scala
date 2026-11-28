package com.willmolloy.projecteuler.problems.difficultynotset

/**
 * G(N)=∑Nj=1∑ji=1gcd(i,j).
 *
 * You are given: G(10)=122.
 *
 * Find G(1011). Give your answer modulo 998244353
 */
final class P625GcdSum {

  def apply(n: BigInt, mod: Long = -1): BigInt = {
    var sum = BigInt(0)
    var i = BigInt(1)
    while (i <= n) {
      var j = BigInt(1)
      while (j <= i) { // Totient
        sum += i.gcd(j)
        j += 1
      }
      i += 1
    }
    if (mod > 0) {
      sum % mod
    } else {
      sum
    }
  }
}
