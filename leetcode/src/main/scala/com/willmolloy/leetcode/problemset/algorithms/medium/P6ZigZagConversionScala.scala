package com.willmolloy.leetcode.problemset.algorithms.medium

import scala.collection.mutable.ArrayBuffer

/**
 * Created by Will on 20/01/2019
 *
 * Description: The string "PAYPALISHIRING" is written in a zigzag pattern on a given number of rows
 * like this: (you may want to display this pattern in a fixed font for better legibility)
 *
 * And then read line by line: "PAHNAPLSIIGYIR"
 *
 * Write the code that will take a string and make this conversion given a number of rows.
 *
 * Runtime: O(n), parse string once
 *
 * External links: https://leetcode.com/problems/zigzag-conversion/
 */
final class P6ZigZagConversionScala extends P6ZigZagConversion {

  override def convert(s: String, numRows: Int): String = {
    if (numRows < 2) {
      return s
    }
    // Go up to n (numRows), and back, and forth; storing in array of strings until input string is depleted
    // Could use nested loops, but still O(n), maybe reduce overhead but we only care about time complexity :)
    var i = 0
    var forward = true
    val array = ArrayBuffer.fill(numRows)("")

    s.split("")
      .foreach(c => { // leetcode doesn't allow chars().foreach( ... )
        array(i) += c
        if (forward) {
          i += 1
        } else {
          i -= 1
        }
        if (i == numRows - 1 || i == 0) {
          forward = !forward
        }
      })

    array.mkString
  }
}
