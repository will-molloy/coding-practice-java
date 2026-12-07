package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.debug
import com.willmolloy.adventofcode.common.grid.Point
import kotlin.collections.listOf

/** https://adventofcode.com/2026/day/7 */
object Day7 : Day(2026, 7) {

  private sealed interface Instruction {
    val key: String

    data class At(override val key: String, val point: Point) : Instruction

    data class From(override val key: String, val point: Point, val from: String) : Instruction

    data class FromInverse(override val key: String, val point: Point, val to: String) : Instruction

    data class Between(override val key: String, val x: String, val y: String) : Instruction

    data class BetweenInverse(override val key: String, val a: String, val xOrY: String) :
      Instruction
  }

  private val parsers: Map<Regex, (MatchResult.Destructured) -> Instruction> =
    mapOf(
      Regex("""([A-Z]+) is at ([+-]?\d+),([+-]?\d+)""") to
        { [name, x, y] ->
          Instruction.At(name, Point(x, y))
        },
      Regex("""([A-Z]+) is ([+-]?\d+),([+-]?\d+) from ([A-Z]+)""") to
        { [name, x, y, from] ->
          Instruction.From(name, Point(x, y), from)
        },
      Regex("""([A-Z]+) is between ([A-Z]+) and ([A-Z]+)""") to
        { [name, x, y] ->
          Instruction.Between(name, x, y)
        },
    )

  private val extendedParsers: Map<Regex, (MatchResult.Destructured) -> List<Instruction>> =
    mapOf(
      Regex("""([A-Z]+) is at ([+-]?\d+),([+-]?\d+)""") to
        { [name, x, y] ->
          listOf(Instruction.At(name, Point(x, y)))
        },
      Regex("""([A-Z]+) is ([+-]?\d+),([+-]?\d+) from ([A-Z]+)""") to
        { [name, x, y, from] ->
          listOf(
            Instruction.From(name, Point(x, y), from),
            Instruction.FromInverse(from, Point(x, y), name),
          )
        },
      Regex("""([A-Z]+) is between ([A-Z]+) and ([A-Z]+)""") to
        { [name, x, y] ->
          listOf(
            Instruction.Between(name, x, y),
            Instruction.BetweenInverse(x, name, y),
            Instruction.BetweenInverse(y, name, x),
          )
        },
    )

  private fun parse(input: Input): Map<String, Instruction> =
    input
      .readLines()
      .map {
        parsers.firstNotNullOfOrNull { [regex, match] ->
          regex.matchEntire(it)?.destructured?.let(match)
        } ?: error("No parser matches: $it")
      }
      .associateBy { it.key }

  private fun parseExtended(input: Input): Map<String, List<Instruction>> {
    val map = mutableMapOf<String, MutableList<Instruction>>()
    for (line in input.readLines()) {
      val instructions =
        extendedParsers.firstNotNullOfOrNull { [regex, match] ->
          regex.matchEntire(line)?.destructured?.let(match)
        } ?: error("No parser matches: $line")
      for (instruction in instructions) {
        map.getOrPut(instruction.key) { mutableListOf() }.add(instruction)
      }
    }
    return map
  }

  override fun part1(input: Input): Any {
    // parse the input
    // work backwards from SHOVEL - topo sort essentially?

    val instructions = parse(input)

    // traverse - might need DP?
    fun find(node: String): Point {
      val instruction = instructions.getValue(node)

      return when (instruction) {
        is Instruction.At -> instruction.point
        is Instruction.From -> find(instruction.from) + instruction.point
        is Instruction.Between -> (find(instruction.x) + find(instruction.y)) / 2
        else -> error("Not supported in part1: $instruction")
      }
    }

    return find("SHOVEL")
  }

  override fun part2(input: Input): Any {
    // new plan: traverse from all source nodes... (bottom up)

    val instructions = parseExtended(input)

    val dp = mutableMapOf<String, Point>()

    fun process(node: String, instruction: Instruction) {
//      "process($node, $instruction)".debug()

      if (instruction is Instruction.At) {
        dp[node] = instruction.point
      }

      if (instruction is Instruction.From) {
        val (_, point, from) = instruction

        // we're going bottom up so only need the inverse?
        if (dp.containsKey(node)) {
          dp[from] = dp.getValue(node) - point
        }
        if (dp.containsKey(from)) {
          dp[node] = dp.getValue(from) + point
        }
      }

      if (instruction is Instruction.Between) {
        val (_, x, y) = instruction

        if (dp.containsKey(x) && dp.containsKey(y)) {
          dp[node] = (dp.getValue(x) + dp.getValue(y)) / 2
        }

        if (dp.containsKey(node)) {
          if (dp.containsKey(y)) {
            dp[x] = (dp.getValue(node) * 2) - dp.getValue(y)
          }
          if (dp.containsKey(x)) {
            dp[y] = (dp.getValue(node) * 2) - dp.getValue(x)
          }
        }
      }
    }

    while (true) {
      val size = dp.size
      for ([key, instructions] in instructions) {
        for (instruction in instructions) {
          process(key, instruction)
        }
      }
      if (dp.size == size) {
        break
      }
    }

    return dp.getValue("X")
  }

   fun part2old(input: Input): Any {
    // so X isn't in the map... as are a bunch of other nodes
    // need to fill out what we do know and go from there?
    // or parse the input differently?
    // e.g. A is between X and Y -> store X/Y as well
    // A is p from B:
    // A = B + p
    // B = A - p
    // A is between X and Y:
    // A = (X + Y) / 2
    // X = 2A - Y
    // Y = 2A - X
    // this gonna need DP/cycle detection

    val instructions = parseExtended(input)
    //        instructions.debug()

    val dp = mutableMapOf<String, Point>()

    val exploring = mutableSetOf<String>()

    fun find(node: String): Point? {
      if (dp.containsKey(node)) {
        return dp.getValue(node)
      }

      val instructions = instructions.getValue(node)
//      "find($node) instructions=$instructions".debug()

      exploring.add(node)

      var result: Point? = null

      for (instruction in instructions) {
        if (instruction is Instruction.At) {
          result = instruction.point
          break
        }
        if (instruction is Instruction.From && !exploring.contains(instruction.from)) {
          val from = find(instruction.from)
          if (from != null) {
            result = from + instruction.point
            break
          }
        }
        if (instruction is Instruction.FromInverse && !exploring.contains(instruction.to)) {
          val to = find(instruction.to)
          if (to != null) {
            result = to - instruction.point
            break
          }
        }
        if (
          instruction is Instruction.Between
        ) {
          if (exploring.contains(instruction.x) || exploring.contains(instruction.y)) {
            continue
          }

          val x = find(instruction.x)
          val y = find(instruction.y)
          if (x != null && y != null) {
            result = (x + y) / 2
            break
          }
        }
        if (instruction is Instruction.BetweenInverse) {
          if (exploring.contains(instruction.a) || exploring.contains(instruction.xOrY)) {
            continue
          }

          val a = find(instruction.a)
          val xOrY = find(instruction.xOrY)
          if (a != null && xOrY != null) {
            result = a * 2 - xOrY
            break
          }
        }
      }

      if (result != null) {
        dp[node] = result
      }
      exploring.remove(node)
      return result
    }

    return find("X") ?: error("Not found")
  }
}
