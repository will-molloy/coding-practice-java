package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.parse
import java.util.concurrent.atomic.AtomicLong
import kotlin.reflect.KClass
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

/** https://adventofcode.com/2026/day/11 */
object Day11 : Day(2026, 11) {

  private sealed interface Instruction {
    data class Add(val x: Long) : Instruction

    data class AddIfLt(val x: Long, val y: Long) : Instruction

    data class AddIfGt(val x: Long, val y: Long) : Instruction

    data class Minus(val x: Long) : Instruction

    data class MinusIfLt(val x: Long, val y: Long) : Instruction

    data class MinusIfGt(val x: Long, val y: Long) : Instruction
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

  private fun Instruction.apply(a: Long): Long =
    when (this) {
      is Instruction.Add -> a + x
      is Instruction.AddIfLt -> if (a < y) a + x else a
      is Instruction.AddIfGt -> if (a > y) a + x else a
      is Instruction.Minus -> x - a
      is Instruction.MinusIfLt -> if (a < y) x - a else a
      is Instruction.MinusIfGt -> if (a > y) x - a else a
    }

  override fun part1(input: Input): Any {
    val instructions = parse(input)
    return instructions.fold(2026L) { acc, instruction -> instruction.apply(acc) }
  }

  private fun Instruction.inverse(fa: Long): List<Long> =
    when (this) {
      // f(a) = a + x
      //    a = f(a) - x
      is Instruction.Add -> listOf(fa - x)

      // LT/GT need to fork?
      // there are ~100 ifs so 2^100... going to need dp?

      // would expect:
      // x = 10, y = 100
      // f(a) = a + 10 if a < 100
      // 99 -> 89
      // 100 -> 100 | 90
      // 101 -> 101 | 91
      // ...
      // 109 -> 109 | 99
      // 110 -> 110
      // interesting...
      // 3 ranges: [-∞,100) + [100, 110) + [110, ∞]
      // if(f(a) < 100) f(a) - 10 elseif(f(a) < 110) f(a) | f(a) - 10 else f(a)

      // does that hold for negative x/y?
      // x = -10, y = -100
      // forward: f(a) = a - 10 if a < -100
      // reverse:    a = if(f(a) < -100) f(a) + 10 elseif(f(a) < -110) f(a) | f(a) + 10 else f(a)
      // already looks wrong with < -110 after -100
      // the range is empty: [-100, -110), so nothing will fork?
      // -99 -> -99
      // -100 -> -100
      // -101 -> -91... but -91 isn't < -100
      // -109 -> -99... same
      // -110 -> -100... same
      // -111 -> -101
      // no fork?

      // no elseif:
      // if (f(a) >= y) -> f(a)
      // if (f(a) - x < y) -> f(a) - x
      // x = 10, y = 100
      // 99 -> 89
      // 100 -> 100 | 90
      // 109 -> 109 | 99
      // 110 -> 110
      // x = -10, y = -100
      // -99 -> -99
      // -100 -> -100
      // -101 -> nothing
      // seems to work...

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

  override fun part2(input: Input): Any {
    val instructions = parse(input).reversed()

    // apply in reverse -> dfs/dp
    // dp not applicable ??? subtrees never overlap, checking (node, i)
    // need to return RANGES... lol why not just walk thru the example, wasted so much time

    val count = AtomicLong(0L)

    suspend fun dfs(node: Long, depth: Int): Unit = coroutineScope {
      if (depth == instructions.size) {
        count.incrementAndGet()
      } else {
        val adjNodes = instructions[depth].inverse(node)
        adjNodes.forEach { launch { dfs(it, depth + 1) } }
      }
    }

    runBlocking(Dispatchers.Default) { dfs(2026L, 0) }
    return count.get()
  }
}
