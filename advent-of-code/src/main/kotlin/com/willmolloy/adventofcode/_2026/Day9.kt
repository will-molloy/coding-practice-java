package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.checkSquare
import com.willmolloy.adventofcode.common.extensions.debug
import com.willmolloy.adventofcode.common.grid.CharGrid
import com.willmolloy.adventofcode.common.grid.Direction
import com.willmolloy.adventofcode.common.grid.MutableCharGrid
import com.willmolloy.adventofcode.common.grid.Point

/** https://adventofcode.com/2026/day/9 */
object Day9 : Day(2026, 9) {

  private data class Shape(val shape: Char, val connects: Set<Direction>, val value: Int)

  private val shapes: Map<Char, Shape> =
    listOf(
        Shape('|', setOf(Direction.UP, Direction.DOWN), 2),
        Shape('-', setOf(Direction.LEFT, Direction.RIGHT), 3),
        Shape('F', setOf(Direction.RIGHT, Direction.DOWN), 5),
        Shape('7', setOf(Direction.LEFT, Direction.DOWN), 7),
        Shape('L', setOf(Direction.RIGHT, Direction.UP), 11),
        Shape('J', setOf(Direction.LEFT, Direction.UP), 13),
      )
      .associateBy { it.shape }
      .withDefault { Shape('.', setOf(), 0) }

  private enum class TraceState {
    Connected,
    Blocked,
    Unknown,
  }

  // key here is the triple state, i.e. Unknown is neither Blocked nor Connected
  private fun traceAt(grid: CharGrid, point: Point, dir: Direction): TraceState {
    val neighbour = point.move(dir)
    if (!grid.inbounds(neighbour)) {
      return TraceState.Blocked
    }
    if (grid[neighbour] == '.') {
      return TraceState.Unknown
    }
    if (dir.opposite() in (shapes.getValue(grid[neighbour]).connects)) {
      return TraceState.Connected
    }
    return TraceState.Blocked
  }

  private fun moves(grid: CharGrid, point: Point): Set<Char> {
    val tracesAt = Direction.straight().associateWith { traceAt(grid, point, it) }
    return shapes
      .filter { [_, shape] ->
        tracesAt.all { [dir, state] ->
          if (dir in shape.connects) state != TraceState.Blocked else state != TraceState.Connected
        }
      }
      .keys
  }

  override fun part1(input: Input): Long {
    // keep going until nothing changes...? (while loop)
    // is this like the sudoku problem, need to back-track when a move is invalid?
    // but the board is massive... not sure backtracking would complete

    val grid = input.readCharGrid().checkSquare().toMutable()
    propagate(grid)
    grid.debug()
    return sum(grid)
  }

  override fun part2(input: Input): Long {
    // now it's backtracking?
    // start from corner (top left = 'F')?
    // start with the part1 grid (traces placed regardless)
    // need to keep pruning it - propagate after each move?

    // rough algo:
    // - start with part1 grid (propagation)
    // - then loop points, compute same 'moves'
    // - recursively try all 'moves' (dfs)
    //   - after each one -> propagation again
    // - backtrack when grid becomes invalid (no moves or closed a sub-circuit)
    // ^ the key is this sub-circuit check (pruning) otherwise it doesn't complete

    val grid = input.readCharGrid().checkSquare().toMutable()
    val total = grid.count { grid[it] != '#' }
    propagate(grid)
    dfs(grid, total)
    grid.debug()
    return sum(grid)
  }

  /**
   * Only makes guaranteed moves.
   *
   * @return the cells which were changed.
   */
  private fun propagate(grid: MutableCharGrid): Set<Point> {
    val changed = mutableSetOf<Point>()

    // multi-source BFS
    val queue = ArrayDeque<Point>()
    queue.addAll(grid.filter { grid[it] == '.' })

    while (queue.isNotEmpty()) {
      val node = queue.removeFirst()

      // check once more as a previous source may have already moved it
      if (!grid.inbounds(node) || grid[node] != '.') {
        continue
      }

      val moves = moves(grid, node)
      if (moves.size == 1) {
        grid[node] = moves.single()
        changed.add(node)

        // explore adjNodes
        val adj = Direction.straight().map { node.move(it) }
        queue.addAll(adj)
      }
    }
    return changed
  }

  /**
   * Tries every valid move recursively.
   *
   * @return `true` if the circuit is complete.
   */
  private fun dfs(grid: MutableCharGrid, total: Int): Boolean {
    val node = grid.firstOrNull { grid[it] == '.' }
    if (node == null) {
      // circuit must be valid, already checked every move
      return true
    }

    val moves = moves(grid, node)
    for (move in moves) {
      grid[node] = move
      if (isSubCircuit(grid, total, node)) {
        // backtrack
        grid[node] = '.'
      } else {
        val propagateNodes = propagate(grid)
        if (propagateNodes.any { isSubCircuit(grid, total, it) } || !dfs(grid, total)) {
          // backtrack
          grid[node] = '.'
          propagateNodes.forEach { grid[it] = '.' }
        } else {
          // solved
          return true
        }
      }
    }
    // no valid moves
    return false
  }

  private fun isSubCircuit(grid: CharGrid, total: Int, start: Point): Boolean {
    // pick 1 of the 2 directions to start with
    var dir = shapes.getValue(grid[start]).connects.first()
    var node = start
    var count = 0
    do {
      node = node.move(dir)
      count++
      if (!grid.inbounds(node) || grid[node] == '#' || grid[node] == '.') {
        return false
      }
      // follow the other direction from where we came
      dir = shapes.getValue(grid[node]).connects.single { it != dir.opposite() }
    } while (node != start)
    return count < total
  }

  private fun sum(grid: CharGrid): Long = grid.sumOf {
    val value = shapes.getValue(grid[it]).value
    val pos = it.x * 1000 + it.y + 1
    value * pos
  }
}
