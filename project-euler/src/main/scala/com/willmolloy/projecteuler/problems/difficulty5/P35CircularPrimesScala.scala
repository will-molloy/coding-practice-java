package com.willmolloy.projecteuler.problems.difficulty5

import com.google.common.math.IntMath.isPrime

import scala.annotation.tailrec

/**
 * The number, 197, is called a circular prime because all rotations of the digits: 197, 971, and
 * 719, are themselves prime.
 *
 * There are thirteen such primes below 100: 2, 3, 5, 7, 11, 13, 17, 31, 37, 71, 73, 79, and 97.
 *
 * How many circular primes are there below one million?
 */
final class P35CircularPrimesScala extends P35CircularPrimes {

  override def numCircularPrimesBelow(limit: Int): Long = apply(limit)

  // Can optimise by ignoring rotated values. e.g 13 = 31, 107 = 710 = 071
  // See problem 30, 34 for this.
  def apply(below: Int): Int = 2 until below count isCircularPrime

  def isCircularPrime(n: Int): Boolean = rotations(n.toString) forall (s => isPrime(s.toInt))

  @tailrec
  def rotations(s: String, seq: Seq[String] = Seq.empty): Seq[String] = {
    if (seq.length == s.length) {
      seq
    } else {
      val next = s.takeRight(s.length - 1) + s.head
      rotations(next, seq ++ Seq(next))
    }
  }
}
