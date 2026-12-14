package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.freq
import com.willmolloy.adventofcode.common.extensions.product

/** https://adventofcode.com/2026/day/1 */
object Day1 : Day(2026, 1) {

  override fun part1(input: Input): Long {
    val freq = input.readNums().asIterable().freq()
    return freq.entries.sortedByDescending { it.value }.take(3).map { it.key }.product()
  }

  override fun part2(input: Input): Long {
    val freq = input.readNums().asIterable().freq()
    return freq.entries.sortedBy { it.value }.take(3).map { it.key }.product()
  }
}
