package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.freq

/** https://adventofcode.com/2026/day/2 */
object Day2 : Day(2026, 2) {

  private const val waypoints = "roygbv"
  private val dists = waypoints.associateWith { a ->
    waypoints.associateWith { b ->
      // shift the range to [1, n] for the a=b case
      (waypoints.indexOf(b) - waypoints.indexOf(a) - 1).mod(waypoints.length) + 1
    }
  }

  private fun dist(a: Char, b: Char): Int = dists.getValue(a).getValue(b)

  override fun part1(input: Input): Any {
    var loc = 'r'
    var res = 0

    for (next in input.readString()) {
      res += dist(loc, next)
      loc = next
    }
    return res
  }

  override fun part2(input: Input): Any {
    val leftover = input.readString().freq()

    var loc = 'r'
    var res = 0

    while (!leftover.isEmpty()) {
      val (next, d) =
        waypoints.filter { leftover[it] > 0 }.map { it to dist(loc, it) }.maxBy { it.second }
      // greedily consume all waypoints of the same colour
      res += d + waypoints.length * (leftover[next] - 1)
      leftover[next] = 0
      loc = next
    }
    return res
  }
}
