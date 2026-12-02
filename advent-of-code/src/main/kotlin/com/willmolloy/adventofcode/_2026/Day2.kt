package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.debug

/** https://adventofcode.com/2026/day/2 */
object Day2 : Day(2026, 2) {

  override fun part1(input: Input): Any {
    val waypoint = "roygbv".repeat(1000)
    var i = 0

    for (c in input.readString()) {
      while (waypoint[i] != c) {
        i++
      }
      i++
    }
    return i - 1
  }

  override fun part2(input: Input): Any {
    val waypoint = "roygbv"
    val dists = mapOf(
      'r' to mapOf('r' to 6, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5),
      'o' to mapOf('o' to 6, 'y' to 1, 'g' to 2, 'b' to 3, 'v' to 4, 'r' to 5),
      'y' to mapOf('y' to 6, 'g' to 1, 'b' to 2, 'v' to 3, 'r' to 4, 'o' to 5),
      'g' to mapOf('g' to 6, 'b' to 1, 'v' to 2, 'r' to 3, 'o' to 4, 'y' to 5),
      'b' to mapOf('b' to 6, 'v' to 1, 'r' to 2, 'o' to 3, 'y' to 4, 'g' to 5),
      'v' to mapOf('v' to 6, 'r' to 1, 'o' to 2, 'y' to 3, 'g' to 4, 'b' to 5),
    )

    val leftover = input.readString().toCharArray().toMutableList()
    var loc = 'r'
    var res = 0
    while (leftover.isNotEmpty()) {
      val next = leftover.maxBy { dists[loc]?.get(it) ?: error("ERROR") }
      res += dists[loc]?.get(next)  ?: error("ERROR")
      leftover.remove(next)
      loc = next
    }

    return res
  }
}
