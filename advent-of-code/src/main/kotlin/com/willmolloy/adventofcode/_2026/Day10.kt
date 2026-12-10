package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.debug
import com.willmolloy.adventofcode.common.extensions.product
import com.willmolloy.adventofcode.common.grid.CharGrid
import com.willmolloy.adventofcode.common.grid.Direction
import com.willmolloy.adventofcode.common.grid.Point
import java.util.PriorityQueue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.runBlocking

/** https://adventofcode.com/2026/day/10 */
object Day10 : Day(2026, 10) {

  private fun parse(input: Input): List<CharGrid> {
    val regions = input.readLines().joinToString("\n").split("\n\n").map { it.lines() }
    return regions.map { CharGrid(it) }
  }

  private fun checkGrid(i: Int, grid: CharGrid) {
    val robots = grid.filter { grid[it] == '@' }.toSet()
    val shelters = grid.filter { grid[it] == 'S' }.toSet()
    "Grid ${i + 1} (${robots.size} robots, ${shelters.size} shelters):\n$grid".debug()
    check(robots.size == shelters.size)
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
        .onEachIndexed(::checkGrid)
        .mapIndexed { i, grid ->
          async {
            val robots = grid.filter { grid[it] == '@' }.toSet()
            val shelters = grid.filter { grid[it] == 'S' }.toSet()
            val shortestPathsToShelters = shortestPaths(grid, shelters)
            robots
              .sumOf { shortestPathsToShelters.getValue(it) }
              .toLong()
              .also { "Solved grid ${i + 1} = $it".debug() }
          }
        }
        .awaitAll()
        .product()
    }
  }

  /** @return Shortest path from [sources] to every other (reachable) node. */
  private fun shortestPaths(grid: CharGrid, sources: Set<Point>): Map<Point, Int> {
    data class State(val node: Point, val depth: Int)

    // multi-source BFS
    val queue = ArrayDeque<State>()
    queue.addAll(sources.map { State(it, 0) })

    val seen = mutableMapOf<Point, Int>()

    while (queue.isNotEmpty()) {
      val [node, depth] = queue.removeFirst()
      if (seen.putIfAbsent(node, depth) != null) {
        continue
      }

      for (dir in Direction.straight()) {
        val adjNode = node.move(dir)
        if (grid.inbounds(adjNode) && grid[adjNode] != '#' && !seen.containsKey(adjNode)) {
          queue.add(State(adjNode, depth + 1))
        }
      }
    }
    return seen
  }

  override fun part2(input: Input): Any {
    val grids = parse(input)

    // hmm is it still BFS?
    // yes BFS needed for shortest path
    // the state just changes to Set<Point> (all robots)

    // btw shelters.size = robots.size? -> yes
    // and again don't have to worry about robots passing each other...
    // they each reach one shelter only

    // ok BFS too slow... need A*, but it's not weighted?
    // No it's dijkstra that requires weights. A* is adding any heuristic

    // BFS: f(n) = g(n)
    // A*:  f(n) = g(n) + h(n)
    // where g(n) = cost start -> n
    //       h(n) = problem specific heuristic

    // we can use h(n) = distance to S ... for all robots, sum or max?
    // ^use max since the robots move together
    // e.g. if there are 3 robots with dist to S: [8, 8, 12]
    // then it must take _at least_ 12 moves for the robots to all reach an S (lower bound)
    // A* only works when h(n) is a lower bound (*for shortest path search)

    return runBlocking(Dispatchers.Default) {
      grids
        .onEachIndexed(::checkGrid)
        .mapIndexed { i, grid ->
          async {
            val robots = grid.filter { grid[it] == '@' }.toSet()
            val shelters = grid.filter { grid[it] == 'S' }.toSet()
            shortestPathBroadcast(grid, robots, shelters).toLong().also {
              "Solved grid ${i + 1} = $it".debug()
            }
          }
        }
        .awaitAll()
        .product()
    }
  }

  private fun shortestPathBroadcast(
    grid: CharGrid,
    robots: Set<Point>,
    shelters: Set<Point>,
  ): Int {
    data class State(val robots: Set<Point>, val depth: Int, val maxDistToS: Int)

    // pre-compute dist to S for lookup
    val distsToS = shortestPaths(grid, shelters)
    fun maxDistToS(robots: Set<Point>) = robots.maxOf { distsToS.getValue(it) }

    // A* search:
    // f(n) = g(n) + h(n)
    // g(n) = depth
    // h(n) = max(robots -> dist to S) (explanation above)
    // tie-breaker: deepest node
    val queue =
      PriorityQueue<State>(
        compareBy<State> { it.depth + it.maxDistToS }.thenByDescending { it.depth },
      )
    queue.add(State(robots, 0, maxDistToS(robots)))

    val seen = mutableSetOf<Set<Point>>()

    while (queue.isNotEmpty()) {
      val [robots, depth] = queue.remove()
      if (!seen.add(robots)) {
        continue
      }
      if (robots == shelters) {
        return depth
      }

      for (dir in Direction.straight()) {
        val nextRobots =
          robots
            .map {
              val next = it.move(dir)
              if (grid.inbounds(next) && grid[next] != '#') next else it
            }
            .toSet()
        // note: can't add to seen yet, we could visit this node again with a lower f(n)
        // (specifically g(n) since h(n) in this case is fixed for some set of robot points)
        // BFS can add to seen here since it traverses in g(n) (depth) order (no priority queue)
        // rule of thumb: mark seen when cost is lowest, i.e. popped from (priority) queue
        if (!seen.contains(nextRobots)) {
          queue.add(State(nextRobots, depth + 1, maxDistToS(nextRobots)))
        }
      }
    }
    return -1
  }
}
