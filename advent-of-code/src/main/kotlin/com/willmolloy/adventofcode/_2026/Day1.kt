package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input

/** https://adventofcode.com/2026/day/1 */
object Day1 : Day(2026, 1) {

  override fun part1(input: Input): Any {
    val nums = input.readLinesOfNums().flatMap { it.toList() }

    val freq = mutableMapOf<Long, Long>()
    for (num in nums) {
      freq[num] = freq.getOrDefault(num, 0) + 1
    }

    val e = freq.entries.sortedBy { e -> e.value }.reversed()

    return e[0].key * e[1].key * e[2].key
  }

  override fun part2(input: Input): Any {
    val nums = input.readLinesOfNums().flatMap { it.toList() }

    val freq = mutableMapOf<Long, Long>()
    for (num in nums) {
      freq[num] = freq.getOrDefault(num, 0) + 1
    }

    val e = freq.entries.sortedBy { e -> e.value }

    return e[0].key * e[1].key * e[2].key
  }
}
