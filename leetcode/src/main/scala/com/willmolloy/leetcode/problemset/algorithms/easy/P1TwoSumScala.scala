package com.willmolloy.leetcode.problemset.algorithms.easy

import scala.collection.mutable
import scala.util.boundary
import scala.util.boundary.break

final class P1TwoSumScala extends P1TwoSum {

  override def solve(ints: Array[Int], target: Int): Array[Int] = boundary {
    val map = mutable.Map[Int, Int]()
    for (i <- ints.indices) {
      if (map.contains(ints(i))) {
        break(Array(map(ints(i)), i))
      }
      map(target - ints(i)) = i
    }
    Array.empty
  }
}
