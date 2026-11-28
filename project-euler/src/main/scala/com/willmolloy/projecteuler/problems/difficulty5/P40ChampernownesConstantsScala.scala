package com.willmolloy.projecteuler.problems.difficulty5

import scala.jdk.CollectionConverters.*

/**
 * An irrational decimal fraction is created by concatenating the positive integers:
 *
 * 0.123456789101112131415161718192021...
 *
 * It can be seen that the 12th digit of the fractional part is 1.
 *
 * If dn represents the nth digit of the fractional part, find the value of the following
 * expression.
 *
 * d1 × d10 × d100 × d1000 × d10000 × d100000 × d1000000
 */
final class P40ChampernownesConstantsScala extends P40ChampernownesConstants {

  override def apply(digits: java.util.Set[Integer]): Int =
    apply(digits.asScala.map(_.toInt).toVector)

  // Maybe a smarter way e.g. consider length of current number
  def apply(dns: Vector[Int]): Int = {
    val (min, max) = (dns.min, dns.max)
    val digits = Iterator.from(min).flatMap(_.toString.map(_.asDigit)).take(max).toVector
    dns.map(i => digits(i - min)).product
  }
}
