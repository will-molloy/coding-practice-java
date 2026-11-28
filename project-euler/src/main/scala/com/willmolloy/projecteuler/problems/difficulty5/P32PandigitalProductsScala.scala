package com.willmolloy.projecteuler.problems.difficulty5

import scala.collection.mutable.ArrayBuffer
import scala.language.postfixOps

/**
 * We shall say that an n-digit number is pandigital if it makes use of all the digits 1 to n
 * exactly once; for example, the 5-digit number, 15234, is 1 through 5 pandigital.
 *
 * The product 7254 is unusual, as the identity, 39 × 186 = 7254, containing multiplicand,
 * multiplier, and product is 1 through 9 pandigital.
 *
 * Find the sum of all products whose multiplicand/multiplier/product identity can be written as a 1
 * through 9 pandigital.
 *
 * HINT: Some products can be obtained in more than one way so be sure to only include it once in
 * your sum.
 */
final class P32PandigitalProductsScala extends P32PandigitalProducts {

  override def pandigitalProductsSum(bound: Int): Int = apply(1 to bound mkString)

  def apply(digits: String): Int = {
    require(digits.length > 2)
    digits.permutations.flatMap(products).toSet.sum
  }

  private def products(digits: String): collection.Seq[Int] = {
    val buffer = ArrayBuffer[Int]()
    1 to digits.length - 2 foreach (i =>
      1 until digits.length - i foreach (j => {
        val multiplicand = digits take i toInt
        val multiplier = digits slice (i, j + i) toInt
        val candidateProduct = digits takeRight (digits.length - j - i) toInt
        val actualProduct = multiplicand * multiplier
        if (candidateProduct == actualProduct) {
          buffer += actualProduct
        }
      })
    )
    buffer
  }
}
