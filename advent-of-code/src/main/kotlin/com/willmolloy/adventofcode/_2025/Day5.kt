package com.willmolloy.adventofcode._2025

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.merge
import com.willmolloy.adventofcode.common.extensions.parse
import com.willmolloy.adventofcode.common.extensions.size

/** https://adventofcode.com/2025/day/5 */
object Day5 : Day(2025, 5) {

  override fun part1(input: Input): Int {
    val ranges = getMergedRanges(input)

    return input
      .readLines()
      .filterNot { it.contains('-') || it.isBlank() }
      .map { it.toLong() }
      .count { ranges.any { range -> range.contains(it) } }
  }

  override fun part2(input: Input): Long {
    return getMergedRanges(input).sumOf { it.size }
  }

  private fun getMergedRanges(input: Input): List<LongRange> {
    val ranges =
      input
        .readLines()
        .filter { it.contains('-') }
        .map { Regex("""(\d+)-(\d+)""").parse<LongRange>(it) }
    return ranges.merge()
  }
}
