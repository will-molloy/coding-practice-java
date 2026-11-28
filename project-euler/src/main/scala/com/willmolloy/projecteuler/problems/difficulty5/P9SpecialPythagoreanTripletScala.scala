package com.willmolloy.projecteuler.problems.difficulty5

import org.apache.commons.lang3.tuple.Triple

import java.util.Optional
import scala.util.boundary
import scala.util.boundary.break

/**
 * A Pythagorean triplet is a set of three natural numbers, a < b < c, for which, a2 + b2 = c2 For
 * example, 32 + 42 = 9 + 16 = 25 = 52.
 *
 * There exists exactly one Pythagorean triplet for which a + b + c = 1000. Find the product abc.
 */
final class P9SpecialPythagoreanTripletScala extends P9SpecialPythagoreanTriplet {

  override def apply(perimeter: Int): Optional[Triple[Integer, Integer, Integer]] =
    specialPythagoreanTriplet(perimeter)
      .map((a, b, c) => Triple.of(Int.box(a), Int.box(b), Int.box(c)))
      .fold(Optional.empty())(Optional.of)

  private def specialPythagoreanTriplet(perimeter: Int): Option[(Int, Int, Int)] = boundary {
    for (a <- 1 to perimeter - 2; b <- a + 1 until perimeter - a) {
      val c = perimeter - a - b
      if (a * a + b * b == c * c) {
        break(Some(a, b, c))
      }
    }
    None
  }
}
