package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.debug
import com.willmolloy.adventofcode.common.grid.Direction

/** https://adventofcode.com/2026/day/9 */
object Day9 : Day(2026, 9) {

  enum class State {
    Connected,
    Blocked,
    Unknown,
  }

  override fun part1(input: Input): Any {
    val grid = input.readCharGrid().toMutable()

    // keep going until nothing changes...? (while loop)
    // is this like the sudoku problem, need to back-track when a move is invalid?
    // but the board is massive... not sure backtracking would complete

    while (true) {
      grid.debug()

      val beforeCount = grid.count { grid[it] == '.' }

      for (point in grid) {
        if (grid[point] != '.') {
          continue
        }

        val left = point.move(Direction.LEFT)
        val right = point.move(Direction.RIGHT)
        val up = point.move(Direction.UP)
        val down = point.move(Direction.DOWN)

        // key here is the triple state, i.e. Unknown is neither Blocked nor Connected
        fun traceLeft(): State =
          if (!grid.inbounds(left)) State.Blocked
          else
            when (grid[left]) {
              '-',
              'F',
              'L' -> State.Connected
              '.' -> State.Unknown
              else -> State.Blocked
            }

        fun traceRight(): State =
          if (!grid.inbounds(right)) State.Blocked
          else
            when (grid[right]) {
              '-',
              '7',
              'J' -> State.Connected
              '.' -> State.Unknown
              else -> State.Blocked
            }

        fun traceUp(): State =
          if (!grid.inbounds(up)) State.Blocked
          else
            when (grid[up]) {
              '|',
              'F',
              '7' -> State.Connected
              '.' -> State.Unknown
              else -> State.Blocked
            }

        fun traceDown(): State =
          if (!grid.inbounds(down)) State.Blocked
          else
            when (grid[down]) {
              '|',
              'L',
              'J' -> State.Connected
              '.' -> State.Unknown
              else -> State.Blocked
            }

        val place = mutableSetOf<Char>()

        if (
          traceLeft() != State.Blocked &&
            traceRight() != State.Blocked &&
            traceUp() != State.Connected &&
            traceDown() != State.Connected
        ) {
          place += '-'
        }
        if (
          traceUp() != State.Blocked &&
            traceDown() != State.Blocked &&
            traceLeft() != State.Connected &&
            traceRight() != State.Connected
        ) {
          place += '|'
        }
        if (
          traceRight() != State.Blocked &&
            traceDown() != State.Blocked &&
            traceLeft() != State.Connected &&
            traceUp() != State.Connected
        ) {
          place += 'F'
        }
        if (
          traceLeft() != State.Blocked &&
            traceDown() != State.Blocked &&
            traceRight() != State.Connected &&
            traceUp() != State.Connected
        ) {
          place += '7'
        }
        if (
          traceRight() != State.Blocked &&
            traceUp() != State.Blocked &&
            traceLeft() != State.Connected &&
            traceDown() != State.Connected
        ) {
          place += 'L'
        }
        if (
          traceLeft() != State.Blocked &&
            traceUp() != State.Blocked &&
            traceRight() != State.Connected &&
            traceDown() != State.Connected
        ) {
          place += 'J'
        }

        if (place.size == 1) {
          grid[point] = place.single()
        }
      }

      val afterCount = grid.count { grid[it] == '.' }
      if (beforeCount == afterCount) {
        break
      }
    }

    return grid.sumOf {
      val value =
        when (grid[it]) {
          '|' -> 2
          '-' -> 3
          'F' -> 5
          '7' -> 7
          'L' -> 11
          'J' -> 13
          else -> 0
        }
      val pos = it.x * 1000 + it.y + 1
      value * pos
    }
  }

  override fun part2(input: Input): Any {
    // now it's backtracking?
    // start from corner (top left = 'F')?

    return -1
  }
}
