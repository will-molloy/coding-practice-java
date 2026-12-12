package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.debug
import com.willmolloy.adventofcode.common.extensions.parse
import kotlin.math.max
import kotlin.reflect.KClass

/** https://adventofcode.com/2026/day/11 */
object Day11 : Day(2026, 11) {

  private sealed interface Instruction {
    sealed interface AddInstruction : Instruction {
      val x: Long
    }

    sealed interface MinusInstruction : Instruction {
      val x: Long
    }

    sealed interface LtInstruction : Instruction {
      val y: Long
    }

    sealed interface GtInstruction : Instruction {
      val y: Long
    }

    data class Add(override val x: Long) : AddInstruction

    data class AddIfLt(override val x: Long, override val y: Long) : AddInstruction, LtInstruction

    data class AddIfGt(override val x: Long, override val y: Long) : AddInstruction, GtInstruction

    data class Minus(override val x: Long) : MinusInstruction

    data class MinusIfLt(override val x: Long, override val y: Long) :
      MinusInstruction, LtInstruction

    data class MinusIfGt(override val x: Long, override val y: Long) :
      MinusInstruction, GtInstruction
  }

  private val parsers: Map<Regex, KClass<out Instruction>> =
    mapOf(
      Regex("""acc = acc \+ (-?\d+)""") to Instruction.Add::class,
      Regex("""acc = acc \+ (-?\d+) if acc < (-?\d+)""") to Instruction.AddIfLt::class,
      Regex("""acc = acc \+ (-?\d+) if acc > (-?\d+)""") to Instruction.AddIfGt::class,
      Regex("""acc = (-?\d+) - acc""") to Instruction.Minus::class,
      Regex("""acc = (-?\d+) - acc if acc < (-?\d+)""") to Instruction.MinusIfLt::class,
      Regex("""acc = (-?\d+) - acc if acc > (-?\d+)""") to Instruction.MinusIfGt::class,
    )

  private fun parse(input: Input): List<Instruction> = input.readLines().map(parsers::parse)

  override fun part1(input: Input): Any {
    val instructions = parse(input)
    return instructions.fold(2026L) { acc, instruction -> instruction.testAndApply(acc) }
  }

  private fun Instruction.testAndApply(a: Long): Long =
    when (this) {
      is Instruction.LtInstruction -> if (a < y) apply(a) else a
      is Instruction.GtInstruction -> if (a > y) apply(a) else a
      else -> apply(a)
    }

  private fun Instruction.apply(a: Long): Long =
    when (this) {
      is Instruction.AddInstruction -> a + x
      is Instruction.MinusInstruction -> x - a
    }

  private const val INF = Int.MAX_VALUE.toLong()

  override fun part2(input: Input): Any {
    val instructions = parse(input)

    // apply in reverse -> dfs/dp
    // dp not applicable ??? subtrees never overlap, checking (node, i)

    // so need to start with [-∞,∞] and apply instructions to ranges instead
    // I ruled this out originally :/
    // otherwise start with [2026, 2026] and apply inversed reversed instructions

    // still getting OOM! Need to merge intervals I guess. build lib for that.

    val seed = -INF..INF
    var ranges = listOf(seed)

    for (instruction in instructions) {
      ranges = instruction.testAndApply(ranges)
    }
    return ranges.count { it.contains(2026L) }
  }

  private fun Instruction.inverse(fa: Long): List<Long> =
    when (this) {
      // f(a) = a + x
      //    a = f(a) - x
      is Instruction.Add -> listOf(fa - x)

      // LT/GT -> forks
      // there are ~100 ifs so 2^100... going to need dp?

      // example:
      // x = 10, y = 100
      // f(a) = a + 10 if a < 100
      // would expect:
      // 99 -> 89
      // 100 -> 100 | 90
      // 101 -> 101 | 91
      // ...
      // 109 -> 109 | 99
      // 110 -> 110
      // interesting...
      // 3 ranges: [-∞,100) + [100, 110) + [110, ∞]

      // f(a) = a + x if a < y
      // if(f(a) >= y) a = f(a)
      // if(f(a) - x < y) a = f(a) - x
      // (see prev commit for full working, including negative x/y)

      is Instruction.AddIfLt ->
        buildList {
          if (fa >= y) add(fa)
          if (fa - x < y) add(fa - x)
        }
      is Instruction.AddIfGt ->
        buildList {
          if (fa <= y) add(fa)
          if (fa - x > y) add(fa - x)
        }

      // f(a) = x - a
      //   -a = f(a) - x
      //    a = x - f(a)
      is Instruction.Minus -> listOf(x - fa)
      is Instruction.MinusIfLt ->
        buildList {
          if (fa >= y) add(fa)
          if (x - fa < y) add(x - fa)
        }
      is Instruction.MinusIfGt ->
        buildList {
          if (fa <= y) add(fa)
          if (x - fa > y) add(x - fa)
        }
    }

  private fun Instruction.testAndApply(ranges: List<LongRange>): List<LongRange> =
    when (this) {
      is Instruction.LtInstruction ->
        ranges.flatMap {
          // all mapped
          if (it.last < y) listOf(apply(it))
          // none mapped
          else if (it.first >= y) listOf(it)
          // fork
          else fork(it)
        }
      is Instruction.GtInstruction ->
        ranges.flatMap {
          // all mapped
          if (it.first > y) listOf(apply(it))
          // none mapped
          else if (it.last <= y) listOf(it)
          // fork
          else fork(it)
        }
      else -> ranges.map { apply(it) }
    }.also {
      "$this\n$ranges -> $it".debug()
    }
      // TODO hmm they always overlap ????
      .let { merge(it).also {
      "merged: $it".debug()
    } }

  private fun Instruction.fork(range: LongRange): List<LongRange> =
    when (this) {
      // apply to < y
      is Instruction.LtInstruction -> listOf(apply(range.first..<y), y..range.last)
      // apply to > y
      is Instruction.GtInstruction -> listOf(range.first..y, apply(y + 1..range.last))
      else -> error("$this shouldn't fork")
    }

  private fun Instruction.apply(range: LongRange): LongRange =
    when (this) {
      is Instruction.AddInstruction -> range.first + x..range.last + x
      is Instruction.MinusInstruction -> x - range.last..x - range.first
    }

  // TODO move to lib
  private fun merge(ranges: List<LongRange>): List<LongRange> {
    val n = ranges.size
    var i = 0

    val sorted = ranges.sortedBy { it.first }
    val result = mutableListOf<LongRange>()

    while(i < n) {
      var end = sorted[i].last
      while (i < n - 1 && sorted[i + 1].first <= end) {
        end = max(end, sorted[i + 1].last)
        i++
      }
      result.add(sorted[i].first..end)
      i++
    }

    return result
  }
}
