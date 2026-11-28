package com.willmolloy.projecteuler.problems.difficulty5

import java.math.BigInteger
import scala.jdk.CollectionConverters.*
import scala.language.postfixOps

/**
 * Work out the first ten digits of the sum of the following one-hundred 50-digit numbers.
 */
final class P13LargeSumScala extends P13LargeSum {

  override def apply(numbers: java.util.List[BigInteger], numDigits: Int): String =
    largeSum(numbers.asScala.map(BigInt(_)).toArray, numDigits)

  private def largeSum(arr: Array[BigInt], until: Int, from: Int = 0): String =
    (arr sum).toString().slice(from, until)
}
