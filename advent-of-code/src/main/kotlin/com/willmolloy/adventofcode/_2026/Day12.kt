package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.checkSquare
import com.willmolloy.adventofcode.common.extensions.debug
import com.willmolloy.adventofcode.common.extensions.pairs
import com.willmolloy.adventofcode.common.grid.CharGrid
import com.willmolloy.adventofcode.common.grid.Direction
import com.willmolloy.adventofcode.common.grid.Point
import java.util.PriorityQueue

/** https://adventofcode.com/2026/day/12 */
object Day12 : Day(2026, 12) {

  private data class Room(
    val name: Char,
    val recursive: CharGrid,
    val mundane: CharGrid,
    val n: Int,
  )

  private fun parse(input: Input): List<Room> =
    input
      .readLines("\n\n\n")
      .map { it.split("\n\n") }
      .map { chunk ->
        check(chunk.size == 3)

        val name =
          checkNotNull(Regex("""Room "(.)":""").matchEntire(chunk[0])).groupValues[1].single()

        val grid1 = CharGrid(chunk[1].lines()).checkSquare()
        val grid2 = CharGrid(chunk[2].lines()).checkSquare()
        check(grid1.size() == grid2.size())

        Room(name, grid1, grid2, grid1.width())
      }
      .also { rooms ->
        val n = rooms.first().n
        check(rooms.all { it.n == n }) { "Room sizes differ" }

        val expectedDoors = Direction.straight().map { doorAt(it, n) }.toSet()
        for (room in rooms) {
          val grid = room.mundane
          val actualDoors =
            grid
              .filter {
                grid[it] == '.' && (it.x == 0L || it.y == 0L || it.x == n - 1L || it.y == n - 1L)
              }
              .toSet()
          check(actualDoors == expectedDoors) { "Room ${room.name} doors are not centered" }
        }
      }

  // assumes doors are centered
  private fun doorAt(side: Direction, n: Int): Point =
    when (side) {
      Direction.UP -> Point(n / 2, 0)
      Direction.DOWN -> Point(n / 2, n - 1)
      Direction.LEFT -> Point(0, n / 2)
      Direction.RIGHT -> Point(n - 1, n / 2)
      else -> error("invalid side $side")
    }

  override fun part1(input: Input): Long {
    // first parse the input
    val rooms = parse(input)

    // 5^10: start('T') + 8 recursive + mundane
    "fully-expanded grid size: ${Math.powExact(rooms.first().n.toLong(), 10)}".debug()

    // can we solve individual rooms and join the shortest path results?
    // for inner rooms: solve from any edge -> any other edge
    // for left rooms: solve from left
    // for right rooms: solve to right
    // ???
    // but we can only go between rooms where they join
    // ^look at the input, the doors are all in the same location across rooms -> that's it??
    // in fact the doors are always centered... add that to checks above

    // how about lazily projecting the rooms. i.e. given coord on the overall grid, we should be
    // able to recurse down to get the actual value
    // the BFS tree would still be too large? it's a start
    // example input: 9765625 x 9765625
    // real input: 6131066257801 x 6131066257801
    // even the example will blowup BFS queue

    // finally a DP problem?
    // since the rooms line-up, we should get repeating sub-problems
    // i.e. solve the base (mundane) grids, then recurse upwards
    // still need to consider left->right on overall grid
    // make the DP return shortest path L/R/T/B -> L/R/T/B (4x4 dist table - excluding same-side)
    // then we can lookup L->R for the last level -> dp[9]['T'][L][R]
    // dp[level][room]
    // base case:
    // dp[0][room] = BFS solutions for each base grid
    // recursive case:
    // dp[level][room] = BFS dp[level - 1][room] over recursive grid - or dijkstra over dist table?

    // consider how they stitch together
    // hmm so base case has 4x doors right -> 4x4 dist table
    // but each level adds 5x doors -> 20x20 -> 100x100 -> it also explodes ?????
    // ^apparently the input has another quirk that allows ignoring this... lol...
    // (the shortest paths are through centered doors even on the recursive rooms)

    // so assuming 4x4 dist table works:
    // stitch the rooms together as a weighted graph using the dist table from previous level
    // when you stitch it:
    // say you start on the Left -> move Right, the cost is dp[level-1][node][Left][Right]
    // and you're now at Left side of the adjNode
    // the State needs both (Point, Side)

    // dp[level -> room -> dist table]
    // btw dp only depends on previous level, so we can drop that out to save space

    // base case
    var dp = rooms.associate { it.name to bfs(it.mundane) }
    // recursive case
    repeat(9) {
      dp = rooms.associate { it.name to dijkstra(it.recursive, dp) }
    }
    // result
    return dp.getValue('T').getValue(Direction.LEFT to Direction.RIGHT)
  }

  private fun bfs(baseRoom: CharGrid): Map<Pair<Direction, Direction>, Long> {
    data class State(val node: Point, val dist: Long)

    fun doorAt(side: Direction) = doorAt(side, baseRoom.width())

    val dists = mutableMapOf<Pair<Direction, Direction>, Long>()

    for ([src, dst] in Direction.straight().pairs()) {
      // could do multi-target... but its small enough
      val target = doorAt(dst)

      val queue = ArrayDeque<State>()
      queue.add(State(doorAt(src), 0))

      val seen = mutableSetOf<Point>()
      seen.add(doorAt(src))

      while (queue.isNotEmpty()) {
        val [node, dist] = queue.removeFirst()

        if (node == target) {
          dists[src to dst] = dist
          dists[dst to src] = dist
          break
        }

        val adjNodes =
          Direction.straight()
            .map { node.move(it) }
            .filter { baseRoom.inbounds(it) && baseRoom[it] == '.' }
            .filter { seen.add(it) }
        adjNodes.forEach { queue.add(State(it, dist + 1)) }
      }
    }
    return dists
  }

  private fun dijkstra(
    recursiveRoom: CharGrid,
    dp: Map<Char, Map<Pair<Direction, Direction>, Long>>,
  ): Map<Pair<Direction, Direction>, Long> {
    data class Node(val point: Point, val side: Direction)
    data class State(val node: Node, val dist: Long)

    fun doorAt(side: Direction) = doorAt(side, recursiveRoom.width())

    val dists = mutableMapOf<Pair<Direction, Direction>, Long>()

    for ([src, dst] in Direction.straight().pairs()) {
      // again, assumes the doors are centered even for the recursive room
      val target = Node(doorAt(dst), dst)

      val queue = PriorityQueue<State>(compareBy { it.dist })
      queue.add(State(Node(doorAt(src), src), 0))

      val seen = mutableSetOf<Node>()

      while (queue.isNotEmpty()) {
        val [node, dist] = queue.remove()
        // similar to A* before, mark seen on pq pop only
        if (!seen.add(node)) {
          continue
        }

        if (node == target) {
          dists[src to dst] = dist
          dists[dst to src] = dist
          break
        }

        val subDists = dp.getValue(recursiveRoom[node.point])

        // again when we stitch it:
        // we're at (node, side): going to -> (node, dir) (+subroom) -> (adjNode, dir.opposite) (+1)

        // edge case when we reach the target, travel through subroom only:
        // (node=target, side) -> (node=target, dir=target.side)
        // (target is never reached otherwise, since its door is at the edge)

        for (dir in Direction.straight()) {
          // first check there's a path through the subroom
          val subroomDist = subDists[node.side to dir] ?: continue

          // check the target now before adjNode inbounds check
          if (node.point == target.point && dir == target.side) {
            queue.add(State(target, dist + subroomDist))
          }

          val adjNode = node.point.move(dir)
          if (!recursiveRoom.inbounds(adjNode)) {
            continue
          }
          queue.add(State(Node(adjNode, dir.opposite()), dist + subroomDist + 1))
        }
      }
    }
    return dists
  }

  override fun part2(input: Input): Nothing = error("No part2")
}
