package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.atLeast
import com.willmolloy.adventofcode.common.extensions.atMost
import com.willmolloy.adventofcode.common.extensions.merge
import com.willmolloy.adventofcode.common.extensions.parse
import com.willmolloy.adventofcode.common.extensions.size
import kotlin.reflect.KClass

/** https://adventofcode.com/2026/day/11 */
object Day11 : Day(2026, 11) {

  private sealed interface Instruction {
    sealed interface AddOp : Instruction {
      val x: Long
    }

    sealed interface MinusOp : Instruction {
      val x: Long
    }

    sealed interface LtCondition : Instruction {
      val y: Long
    }

    sealed interface GtCondition : Instruction {
      val y: Long
    }

    data class Add(override val x: Long) : AddOp

    data class AddIfLt(override val x: Long, override val y: Long) : AddOp, LtCondition

    data class AddIfGt(override val x: Long, override val y: Long) : AddOp, GtCondition

    data class Minus(override val x: Long) : MinusOp

    data class MinusIfLt(override val x: Long, override val y: Long) : MinusOp, LtCondition

    data class MinusIfGt(override val x: Long, override val y: Long) : MinusOp, GtCondition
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

  override fun part1(input: Input): Long {
    val instructions = parse(input)
    return instructions.fold(2026L) { acc, instruction -> instruction.testAndApply(acc) }
  }

  private fun Instruction.testAndApply(a: Long): Long =
    when (this) {
      is Instruction.LtCondition -> if (a < y) apply(a) else a
      is Instruction.GtCondition -> if (a > y) apply(a) else a
      else -> apply(a)
    }

  private fun Instruction.apply(a: Long): Long =
    when (this) {
      is Instruction.AddOp -> a + x
      is Instruction.MinusOp -> x - a
    }

  override fun part2(input: Input): Long {
    val instructions = parse(input)

    // approaches:
    // 1. apply reverse/inverse instructions starting with 2026 -> DFS explosion (~2^100)
    //    and dp not applicable
    // 2. apply forward instructions on range [-∞,∞] -> OOM
    //    (not sure how people got this working?)
    // 3. combination: apply reverse/inverse instructions starting with range [2026,2026]
    //    need to merge to keep the ranges compressed

    val seed = listOf(2026L..2026L)
    val ranges =
      instructions.foldRight(seed) { instruction, acc ->
        instruction.testAndInverse(acc).merge()
      }
    return ranges.sumOf { it.size }
  }

  private fun Instruction.testAndInverse(ranges: List<LongRange>): List<LongRange> =
    when (this) {
      // from before, but applied to ranges:
      // x = 10, y = 100
      // f(a) = a + 10 if a < 100
      //    a = f(a) >= y -> f(a)
      //        f(a) - x < y -> f(a) - x
      // f(a) -> a
      // [95..105] -> [100..105] | [85..95]
      // [100..105] -> [100..105] | [90..95]

      // in general:
      // f(a) >= y -> f(a)
      // a (inverse) < y -> a
      is Instruction.LtCondition ->
        ranges.flatMap {
          listOf(
            // keep >= y
            it.atLeast(y),
            // keep < y
            inverse(it).atMost(y - 1),
          )
        }
      // f(a) <= y -> f(a)
      // a (inverse) > y -> a
      is Instruction.GtCondition ->
        ranges.flatMap {
          listOf(
            // keep <= y
            it.atMost(y),
            // keep > y
            inverse(it).atLeast(y + 1),
          )
        }
      else -> ranges.map { inverse(it) }
    }
    // filter empty ranges afterwards
    // reduces the number of tests from 3 (apply/skip/both) to 2 (apply/skip) to none
    .filter { !it.isEmpty() }

  private fun Instruction.inverse(range: LongRange): LongRange =
    when (this) {
      // f(a) = a + x
      //    a = f(a) - x
      is Instruction.AddOp -> range.first - x..range.last - x
      // f(a) = x - a
      //    a = x - f(a) (range flips)
      is Instruction.MinusOp -> x - range.last..x - range.first
    }
}
