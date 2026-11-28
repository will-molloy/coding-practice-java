package com.willmolloy.hackerrank.interviewpreparationkit.misc.medium

final class PrimalityScala extends Primality {

  override def primality(n: Int): Boolean = n == 2 || n != 1 && (Seq(2) ++ Range.inclusive(
    3,
    Math.sqrt(n).toInt,
    2
  )).forall(n % _ != 0)
}
