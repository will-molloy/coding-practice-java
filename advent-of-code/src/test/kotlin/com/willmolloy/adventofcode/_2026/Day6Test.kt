package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.DayTest
import com.willmolloy.adventofcode.common.grid.Point

object Day6Test : DayTest(Day6) {

  override fun part1() = Answer(6, 1492)

  override fun part2() = Answer(example = Point(x = 12, 22), real = Point(x = 46, y = 48))
}
