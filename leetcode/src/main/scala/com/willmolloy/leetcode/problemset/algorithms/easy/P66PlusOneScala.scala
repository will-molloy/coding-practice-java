package com.willmolloy.leetcode.problemset.algorithms.easy

import scala.util.boundary
import scala.util.boundary.break

/**
 * Created by Will on 26/01/2019
 *
 * Description: Given a non-empty array of digits representing a non-negative integer, plus one to
 * the integer.
 *
 * Runtime: O(n)
 *
 * External links: https://leetcode.com/problems/plus-one/
 */
final class P66PlusOneScala extends P66PlusOne {

  override def plusOne(digits: Array[Int]): Array[Int] = boundary {
    val buffer = digits.toBuffer

    for (i <- (digits.length - 1).to(0, -1)) {
      val digit = buffer(i)

      if (digit != 9) { // Simple case, add one at first non '9' and return
        buffer(i) += 1
        break(buffer.toArray)

      } else { // Turn all '9's into '0's (carry the 1)
        buffer(i) = 0
      }
    }

    // Made beyond the array, prefix '1' and return
    1 +: Array.fill(digits.length)(0)
  }
}
