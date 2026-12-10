package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.debug
import com.willmolloy.adventofcode.common.extensions.product
import com.willmolloy.adventofcode.common.grid.CharGrid
import com.willmolloy.adventofcode.common.grid.Direction
import com.willmolloy.adventofcode.common.grid.Point
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.runBlocking

/** https://adventofcode.com/2026/day/10 */
object Day10 : Day(2026, 10) {

  private fun parse(input: Input): List<CharGrid> {
    val regions = input.readLines().joinToString("\n").split("\n\n").map { it.lines() }
    return regions.map { CharGrid(it.map { it.toCharArray() }.toTypedArray()) }
  }

  override fun part1(input: Input): Any {
    val grids = parse(input)

    // shortest path -> BFS
    // - BFS from each robot to every (reachable) shelter, i.e. return map
    // - then figure out the combination which has the smallest sum

    // don't think we need to worry about robots overlapping/passing each other...
    // if a robot's path requires passing another one, then it's effectively swapping with it?

    // turns out each robot can only reach one shelter ???

    return runBlocking(Dispatchers.Default) {
      grids
        .mapIndexed { i, grid ->
          async {
            val robots = grid.filter { grid[it] == '@' }.toSet()
            val shelters = grid.filter { grid[it] == 'S' }.toSet()
            "${robots.size} robots, ${shelters.size} shelters:\n$grid".debug()
            check(robots.size == shelters.size)

            robots
              .sumOf { robot -> bfs(grid, robot) }
              .toLong()
              .also { "Solved grid ${i + 1} = $it".debug() }
          }
        }
        .awaitAll()
        .product()
    }
  }

  private fun bfs(grid: CharGrid, source: Point): Int {
    val queue = ArrayDeque<Pair<Point, Int>>()
    queue.add(source to 0)

    val seen = mutableSetOf<Point>()
    seen.add(source)

    while (queue.isNotEmpty()) {
      val [node, depth] = queue.removeFirst()
      if (grid[node] == 'S') {
        return depth
      }

      val adjNodes =
        Direction.straight()
          .map { node.move(it) }
          .filter { grid.inbounds(it) && grid[it] != '#' }
          .filter { seen.add(it) }

      queue.addAll(adjNodes.map { it to depth + 1 })
    }
    return -1
  }

  override fun part2(input: Input): Any {
    val grids = parse(input)

    // hmm is it still BFS?
    // yes BFS needed for shortest path
    // the state just changes to Set<Point> (all robots)

    // btw shelters.size = robots.size? -> yes
    // and again don't have to worry about robots passing each other...
    // they each reach one shelter only

    return runBlocking(Dispatchers.Default) {
      grids
        .mapIndexed { i, grid ->
          async {
            val robots = grid.filter { grid[it] == '@' }.toSet()
            val shelters = grid.filter { grid[it] == 'S' }.toSet()
            "${robots.size} robots, ${shelters.size} shelters:\n$grid".debug()
            check(robots.size == shelters.size)

            bfsBroadcast(grid, robots, shelters).toLong().also {
              "Solved grid ${i + 1} = $it".debug()
            }
          }
        }
        .awaitAll()
        .product()
    }
  }

  private fun bfsBroadcast(
    grid: CharGrid,
    robots: Set<Point>,
    shelters: Set<Point>,
  ): Int {
    // bfs state = all robots
    val queue = ArrayDeque<Pair<Set<Point>, Int>>()
    queue.add(robots to 0)

    val seen = mutableSetOf<Set<Point>>()
    seen.add(robots)

    while (queue.isNotEmpty()) {
      val [node, depth] = queue.removeFirst()
      if (node == shelters) {
        return depth
      }

      val adjNodes =
        Direction.straight()
          .map { dir ->
            node
              .map {
                val next = it.move(dir)
                if (grid.inbounds(next) && grid[next] != '#') next else it
              }
              .toSet()
          }
          .filter { seen.add(it) }

      queue.addAll(adjNodes.map { it to depth + 1 })
    }
    return -1
  }
}
