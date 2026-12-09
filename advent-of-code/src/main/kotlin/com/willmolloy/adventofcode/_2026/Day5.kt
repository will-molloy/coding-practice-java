package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.parse
import kotlin.reflect.KClass

/** https://adventofcode.com/2026/day/5 */
object Day5 : Day(2026, 5) {

  private sealed interface Instruction {
    data class Append(val a: Int) : Instruction

    data class Multiply(val a: Int) : Instruction

    data class Divide(val a: Int) : Instruction

    data class Replace(val a: Char, val b: Char) : Instruction

    data object Oct : Instruction

    data object Backspace : Instruction
  }

  private val parsers: Map<Regex, KClass<out Instruction>> =
    mapOf(
      Regex("""\[(\d)]""") to Instruction.Append::class,
      Regex("""\[\*(\d)]""") to Instruction.Multiply::class,
      Regex("""\[/(\d)]""") to Instruction.Divide::class,
      Regex("""\[(\d)->(\d)]""") to Instruction.Replace::class,
      Regex("""\[oct]""") to Instruction.Oct::class,
      Regex("""\[bksp]""") to Instruction.Backspace::class,
    )

  private fun parse(input: Input): List<Instruction> =
    input.readString().split(" ").map {
      parsers.firstNotNullOfOrNull { [regex, type] ->
        if (regex.matches(it)) regex.parse(type, it) else null
      } ?: error("No parser matches: $it")
    }

  private fun Instruction.next(node: Long): Long =
    when (this) {
      is Instruction.Append -> node * 10 + a
      is Instruction.Multiply -> node * a
      is Instruction.Divide -> node / a
      is Instruction.Replace -> node.toString().replace(a, b).toLong()
      is Instruction.Oct -> node.toString(8).toLong()
      is Instruction.Backspace -> node / 10
    }

  override fun part1(input: Input): Any {
    // DFS from 0 with max depth 3... simple?
    // lots of regex

    val instructions = parse(input)

    val res = mutableSetOf<Long>()

    fun dfs(node: Long, depth: Int) {
      if (depth > 3) {
        return
      }

      res.add(node)

      for (instruction in instructions) {
        val next = instruction.next(node)
        dfs(next, depth + 1)
      }
    }

    dfs(0, 0)
    return res.sum()
  }

  override fun part2(input: Input): Any {
    // same but max length 4
    // stack overflow :/
    // needs dp to prune already seen paths?
    // nope just need cycle detection...
    // ^can't have this AND depth check so part1 can't reuse it

    val instructions = parse(input)

    val res = mutableSetOf<Long>()

    fun dfs(node: Long, depth: Int) {
      for (instruction in instructions) {
        val next = instruction.next(node)
        if (next <= 9999 && res.add(next)) {
          dfs(next, depth + 1)
        }
      }
    }

    dfs(0, 0)
    return res.sum()
  }
}
