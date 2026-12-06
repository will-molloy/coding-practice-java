package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.grid.Point

/** https://adventofcode.com/2026/day/6 */
object Day6 : Day(2026, 6) {

  private fun parseAdjList(input: Input): Map<Int, Set<Int>> {
    val adjList = mutableMapOf<Int, MutableSet<Int>>()

    for (line in input.readLines()) {
      val split = line.split("-")
      val src = split[0].toInt()
      val dsts = split[1].split(",").map { it.toInt() }

      for (dst in dsts) {
        adjList.getOrPut(src) { mutableSetOf() }.add(dst)
        // bi-directional
        adjList.getOrPut(dst) { mutableSetOf() }.add(src)
      }
    }
    return adjList
  }

  private fun buildGrids(adjList: Map<Int, Set<Int>>): Sequence<List<List<Int>>> = sequence {
    fun degree(node: Int) = adjList.getValue(node).size

    val corners = adjList.filter { degree(it.key) == 2 }.keys
    require(corners.size == 4)

    for (corner in corners) {
      for (adjNode in adjList.getValue(corner)) {
        val grid = mutableListOf<List<Int>>()
        val seen = mutableSetOf(corner, adjNode)

        fun unseenAdjNodes(node: Int) = adjList.getValue(node).filter { !seen.contains(it) }

        // initial row:
        // corner -> adjNode -> ... -> corner, taking edges (degree < 4) only
        val firstRow = mutableListOf(corner, adjNode)
        grid.add(firstRow)

        while (true) {
          val node = firstRow.last()
          val next = unseenAdjNodes(node).single { degree(it) < 4 }
          firstRow.add(next)
          seen.add(next)
          if (corners.contains(next)) {
            break
          }
        }

        // build row by row:
        // nextRow = prevRow adj nodes which haven't been seen yet
        while (true) {
          val prevRow = grid.last()
          val nextRow = prevRow.map { unseenAdjNodes(it).single() }
          grid.add(nextRow)
          seen.addAll(nextRow)
          if (corners.contains(nextRow.last())) {
            break
          }
        }

        check(grid.all { it.size == firstRow.size }) { "grid isn't uniform" }
        check(grid.size == firstRow.size) { "grid isn't square" }
        yield(grid)
      }
    }
  }

  private fun coords(target: Int, grid: List<List<Int>>): Point {
    for (row in grid.indices) {
      for (col in grid.indices) {
        if (grid[row][col] == target) {
          return Point(col, row)
        }
      }
    }
    error("$target not in grid")
  }

  override fun part1(input: Input): Any {
    // original plan: middle = node with max degree... fails beyond 3x3 example lol
    // ^but it was on the right path, degree is needed to find corners, edges, and inner nodes
    // and ultimately build the grid

    // original approach avoided building the grid
    // (BFS from the 4 corners until we find a node which has all 4 dists equal)

    // part2 required the grid so reused it here

    val adjList = parseAdjList(input)

    val grid = buildGrids(adjList).first()
    val n = grid.size
    return grid[n / 2][n / 2]
  }

  override fun part2(input: Input): Any {
    // need to build the grid now

    val adjList = parseAdjList(input)
    val example = adjList.size == 9

    val targetCoords =
      if (example) mapOf(1 to Point(11, 20), 2 to Point(10, 22), 3 to Point(12, 20))
      else mapOf(1 to Point(47, 30), 2 to Point(29, 59), 3 to Point(56, 35))

    val target = if (example) 7 else 2026

    // try all 8 grid orientations
    for (grid in buildGrids(adjList)) {
      val c1 = coords(1, grid)
      val c2 = coords(2, grid)
      val c3 = coords(3, grid)

      // what is the coord system??
      // work back from c1?
      // offset = (47,30) - c1

      val offset = targetCoords.getValue(1) - c1

      if (c2 + offset == targetCoords[2] && c3 + offset == targetCoords[3]) {
        return coords(target, grid) + offset
      }
    }
    error("No solution")
  }
}
