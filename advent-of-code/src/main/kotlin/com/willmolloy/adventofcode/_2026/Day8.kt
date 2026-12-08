package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import kotlin.math.ceil
import kotlin.math.sqrt

/** https://adventofcode.com/2026/day/8 */
object Day8 : Day(2026, 8) {

  private data class Instructions(val seed: String, val start: Long, val length: Int)

  private fun parse(input: Input): Instructions {
    // TODO regex to data class parser
    val [seed, start, length] =
      Regex("""Seed: (.+?)Password start: (\d+)Password length: (\d+)""")
        .matchEntire(input.readString())!!
        .destructured
    return Instructions(
      seed,
      start.toLong(),
      length.toInt(),
    )
  }

  override fun part1(input: Input): Any {
    val [seed, start, length] = parse(input)

    var s = seed
    var step = 1
    while (true) {
      if (start + length < s.length) {
        return s.substring(start.toInt() - 1, start.toInt() - 1 + length)
      }

      s += s.substring(step - 1, step - 1 + step).reversed()
      step++
    }
  }

  override fun part2(input: Input): Any {
    val [seed, start, length] = parse(input).run { copy(start = start + 100_000_000_000_000) }

    // obviously string won't fit, what if we cut the start off each time?
    // no it must be < O(n)

    // does the pattern eventually repeat?
    // consider the example:
    // abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccdeacbedeaccdceacbedeacc
    // 123456789....
    // step 1: s[6] = s[1]
    // step 2: s[7..8] = s[3,2]
    // step 3: s[9..11] = s[5..3]
    // step 4: s[12..15] = s[7..4]
    // can kinda see it with the step*2 above...
    // repeat until s[start, start+length)
    // s[60,68) = ???
    // we want:
    // s[100_000_000_000_060, 100_000_000_000_068) = ???

    // ignoring the offset/reverse (and flipping the sides):
    // 1 = 1
    // 2..3 = 2..3
    // 3..5 = 4..6
    // 4..7 = 7..10
    // 5..9 = 11..15
    // 6..11 = 16..21
    // follows triangular numbers... https://en.wikipedia.org/wiki/Triangular_number

    // formula, where:
    // n = step
    // L = seed.length (offset)
    // T(n) = triangular

    // [n, 2n - 1] = [T(n-1) + 1, T(n)]
    // with offset back in:
    // [n, 2n - 1] = [T(n-1) + 1 + L, T(n) + L]
    // and reversed:
    // [2n - 1, n] = [T(n-1) + 1 + L, T(n) + L]

    // ith element:
    // s[i] = s[(2n - 1) - (i - (T(n-1) + 1 + L))]
    //      = s[T(n-1) + L + 2n - i]
    // restoring n:
    // T(n-1) + 1 + L <= i <= T(n) + L
    // n = ceil(T^-1(i - L))

    fun triangular(n: Long) = (n + 1) * n / 2
    fun triangularRoot(n: Long) = ceil(((sqrt( 8.0 * n + 1) - 1) / 2)).toLong()

    tailrec fun s(i: Long): Char {
      if (i <= seed.length) {
        return seed[i.toInt() - 1]
      } else {
        val offset = seed.length
        val step = triangularRoot(i - offset)
        return s(triangular(step - 1) + offset + 2 * step - i)
      }
    }

    return CharArray(length) { s(start + it) }.concatToString()
  }
}
