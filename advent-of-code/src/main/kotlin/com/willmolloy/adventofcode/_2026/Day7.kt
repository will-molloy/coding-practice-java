package com.willmolloy.adventofcode._2026

import com.microsoft.z3.Context
import com.microsoft.z3.RatNum
import com.microsoft.z3.Status
import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.grid.Point

/** https://adventofcode.com/2026/day/7 */
object Day7 : Day(2026, 7) {

  private sealed interface Instruction {
    val a: String

    data class At(override val a: String, val value: Point) : Instruction

    data class From(override val a: String, val b: String, val value: Point) : Instruction

    data class Between(override val a: String, val b: String, val c: String) : Instruction
  }

  private val parsers: Map<Regex, (MatchResult.Destructured) -> Instruction> =
    mapOf(
      Regex("""([A-Z]+) is at ([+-]?\d+),([+-]?\d+)""") to
        { [a, x, y] ->
          Instruction.At(a, Point(x, y))
        },
      Regex("""([A-Z]+) is ([+-]?\d+),([+-]?\d+) from ([A-Z]+)""") to
        { [a, x, y, b] ->
          Instruction.From(a, b, Point(x, y))
        },
      Regex("""([A-Z]+) is between ([A-Z]+) and ([A-Z]+)""") to
        { [a, b, c] ->
          Instruction.Between(a, b, c)
        },
    )

  private fun parse(input: Input): List<Instruction> =
    input.readLines().map {
      parsers.firstNotNullOfOrNull { [regex, match] ->
        regex.matchEntire(it)?.destructured?.let(match)
      } ?: error("No parser matches: $it")
    }

  override fun part1(input: Input): Any {
    // parse the input
    // work backwards from SHOVEL - topo sort essentially?

    // btw this associateBy is a bug... drops earlier instructions
    val instructions = parse(input).associateBy { it.a }

    // traverse (dfs) - might need DP?
    fun find(node: String): Point {
      val instruction = instructions.getValue(node)

      return when (instruction) {
        is Instruction.At -> instruction.value
        is Instruction.From -> find(instruction.b) + instruction.value
        is Instruction.Between -> (find(instruction.b) + find(instruction.c)) / 2
      }
    }

    return find("SHOVEL")
  }

  override fun part2(input: Input): Any {
    // neither dfs/dp nor bottom-up propagation work
    // X is part of some simultaneous equations, z3 is easiest

    val instructions = parse(input)

    Context().use { z3 ->
      val solver = z3.mkSolver()

      fun mkVar(name: String, axis: Char) = z3.mkRealConst(name + axis)
      fun mkVal(value: Long) = z3.mkReal(value)
      fun getVal(name: String, axis: Char): Long {
        val r = solver.model.eval(mkVar(name, axis), false) as RatNum
        check(r.denominator.int64 == 1L)
        return r.numerator.int64
      }

      for (instruction in instructions) {
        when (instruction) {
          is Instruction.At -> {
            val [a, value] = instruction
            // A = value
            solver.add(z3.mkEq(mkVar(a, 'x'), mkVal(value.x)))
            solver.add(z3.mkEq(mkVar(a, 'y'), mkVal(value.y)))
          }
          is Instruction.From -> {
            val [a, b, value] = instruction
            // A = B + value
            solver.add(z3.mkEq(mkVar(a, 'x'), z3.mkAdd(mkVar(b, 'x'), mkVal(value.x))))
            solver.add(z3.mkEq(mkVar(a, 'y'), z3.mkAdd(mkVar(b, 'y'), mkVal(value.y))))
          }
          is Instruction.Between -> {
            val [a, b, c] = instruction
            // A = (B + C) / 2
            // ...could keep within ints with: A * 2 = B + C
            solver.add(
              z3.mkEq(
                mkVar(a, 'x'),
                z3.mkDiv(z3.mkAdd(mkVar(b, 'x'), mkVar(c, 'x')), mkVal(2)),
              ),
            )
            solver.add(
              z3.mkEq(
                mkVar(a, 'y'),
                z3.mkDiv(z3.mkAdd(mkVar(b, 'y'), mkVar(c, 'y')), mkVal(2)),
              ),
            )
          }
        }
      }
      check(solver.check() == Status.SATISFIABLE)
      return Point(getVal("X", 'x'), getVal("X", 'y'))
    }
  }
}
