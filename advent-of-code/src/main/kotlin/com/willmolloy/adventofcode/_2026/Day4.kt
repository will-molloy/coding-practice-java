package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input

/** https://adventofcode.com/2026/day/4 */
object Day4 : Day(2026, 4) {

  override fun part1(input: Input): Any {
    // r -> g -> b -> r -> g -> b -> r -> g -> b -> r
    // red (r), orange (o), yellow (y), green (g), blue (b), and violet (v)
    // . -> r/o/y/g/b/v -> r -> v

    // DFS to produce all substrings, then smallest substring? can we cut from the front?
    // BFS gives the smallest without searching the entire tree

    return input.readLines().sumOf { solveChunk(it) }
  }

  override fun part2(input: Input): Any {
    // ok DFS/BFS won't cut it, even with pruning e.g. expand only on remaining chars
    // is it DP?

    // solution = chunking the string until chunks don't conflict/overlap
    // i.e. compare the columns and ensure unique, simply ignore '?'
    // rgbrgbrgbr
    // chunk=1
    // r
    // g -> fail (r != g)
    // b
    // ..
    // chunk=2
    // rg
    // br -> fail (r != b)
    // gb
    // rg
    // br
    // chunk=3
    // rgb
    // rgb
    // rgb
    // r -> all pass!

    return solveChunk(input.readString())
  }

  private fun solveChunk(barcode: String): Int {
    val n = barcode.length
    return (1..n).first { ok(barcode, it) }
  }

  private fun ok(barcode: String, size: Int): Boolean {
    val n = barcode.length

    return (0..<size).all { j ->
      // `slice` with `step size` gives us the transposed chunk (columns)
      val column = barcode.slice(j..<n step size)
      column.filter { it != '?' }.toSet().size <= 1
    }
  }
}
