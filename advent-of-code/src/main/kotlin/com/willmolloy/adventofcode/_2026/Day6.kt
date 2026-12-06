package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.debug
import com.willmolloy.adventofcode.common.grid.Point
import kotlin.collections.set

/** https://adventofcode.com/2026/day/6 */
object Day6 : Day(2026, 6) {

  private fun parse(input: Input): Map<Int, Set<Int>> {
    val adjList = mutableMapOf<Int, MutableSet<Int>>()

    for (line in input.readLines()) {
      val split = line.split("-")
      val src = split[0].toInt()
      val dsts = split[1].split(",").map { it.toInt() }

      val set = adjList.getOrPut(src) { mutableSetOf() }
      set.addAll(dsts)

      // bi-directional
      for (dst in dsts) {
        val set = adjList.getOrPut(dst) { mutableSetOf() }
        set.add(src)
      }
    }

    return adjList
  }

  override fun part1(input: Input): Any {
    // middle of grid = most connections ???
    // no... that works for the example (3x3) but not larger grids
    // consider 5x5:
    // all but the edges would have 4 connections
    // need to find a corner piece and go down to get the size, then /2 and travel that depth to the center
    // how to go down? -> grid length = distance from corner to some other corner -> BFS
    // then how to get to centre? BFS again? Only 1 would have that depth??

    // 4--9--2
    // |  |  |
    // 1--6--5
    // |  |  |
    // 3--8--7

    // dist(4,3) = 2 -> grid size
    // dist(4,6) = 2... again for 3x3 this works but 5x5 you get dist=2 for more than the middle

    // is it max(sum(dists)) ?
    // no sum(middle, corner) would all be equal, right?
    // so BFS from the 4 corners until we find a node which has all 4 dists equal

    val adjList = parse(input)

    // find the corners
    val corners = adjList.filter { it.value.size == 2 }.keys
    require(corners.size == 4)

    val nonEdges = adjList.filter { it.value.size > 3 }.keys

    for (target in nonEdges) {
      val cornerDists = corners.associateWith { bfs(it, target, adjList).size }

      if (cornerDists.values.distinct().size == 1) {
        return target
      }
    }
    error("No solution")
  }

  override fun part2(input: Input): Any {
    // need to build the grid...?
    // ffs
    // why not
    // just find a corner and build it out...?
    // worry about flip/rotation after


    // take the corner and step down row by row (doesn't matter which is row/col)

    val adjList = parse(input)
    val example = adjList.size == 9

    val corners = adjList.filter { it.value.size == 2 }.keys.toList()
    require(corners.size == 4)

    fun path(a: Int, b: Int): List<Int> = bfs(a, b, adjList)

    // keep trying until we get the orientation we want
    for (corner in corners) {
      val cornerDists = corners.associateWith {
        val path = path(corner, it)
        path.size
      }

      val alignedCorners = cornerDists.entries.sortedBy { it.value }.drop(1).dropLast(1).map { it.key }
      require(alignedCorners.size == 2)

      val oppositeCorner = corners.single { it != corner && !alignedCorners.contains(it) }

      // now we have:
      // corner -> ... -> aligned[0]
      // v         ...           v
      // aligned[1] -> ... oppositeCorner

      // so we can loop the paths in lockstep to print each row (or gather the grid)

      for (sameRow in alignedCorners) {
        val sameCol = alignedCorners.single { it != sameRow }

        val row = path(corner, sameRow)
        val endRow = path(sameCol, oppositeCorner )

        val grid = row.zip(endRow).map { path(it.first, it.second) }.toList()
        fun coords(target: Int) = coords(target, grid)

        val c1 = coords(1)
        val c2 = coords(2)
        val c3 = coords(3)

        // what is the coord system??
        // work back from c1?
        // offset = (47,30) - c1

        if (example) {
          val offset = Point(11,20) - c1
          if (c2 + offset == Point(10,22) && c3 + offset == Point(12,20)) {
            return coords(7) + offset
          }
        } else {
          val offset = Point(47,30) - c1
          if (c2 + offset == Point(29,59) && c3 + offset == Point(56, 35)) {
            return coords(2026) + offset
          }
        }
      }
    }
    error("No solution")
  }

  private fun bfs(src: Int, target: Int, adjList: Map<Int, Set<Int>>): List<Int> {
    val bfs = ArrayDeque<Pair<Int, List<Int>>>()
    bfs.add(src to listOf(src))
    val seen = mutableSetOf<Int>()

    while(!bfs.isEmpty()) {
      val (node, path) = bfs.removeFirst()

      if (node == target) {
        return path
      }

      for (adjNode in adjList.getValue(node)) {
        if (seen.add(adjNode)) {
          bfs.add(adjNode to path + adjNode)
        }
      }
    }
    error("$src not connected to $target")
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
}
