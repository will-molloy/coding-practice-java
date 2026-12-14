package com.willmolloy.adventofcode._2026

import com.willmolloy.adventofcode.common.Day
import com.willmolloy.adventofcode.common.Input
import com.willmolloy.adventofcode.common.extensions.checkSquare
import com.willmolloy.adventofcode.common.extensions.pairs
import com.willmolloy.adventofcode.common.grid.Direction

/** https://adventofcode.com/2026/day/3 */
object Day3 : Day(2026, 3) {

  override fun part1(input: Input): Any {
    val grid = input.readCharGrid().checkSquare()
    var res = 0

    for (point in grid.filter { grid[it] == '#' }) {
      // from each point look R and D equally

      var offset = 0

      while (true) {
        offset++

        val diag = point.move(Direction.RIGHT_DOWN, offset)
        if (!grid.inbounds(diag)) {
          break
        }

        val right = point.move(Direction.RIGHT, offset)
        val down = point.move(Direction.DOWN, offset)
        if (grid[right] == '#' && grid[down] == '#' && grid[diag] == '#') {
          res++
        }
      }
    }
    return res
  }

  override fun part2(input: Input): Any {
    // initially tried rotating the input and reusing part1... doesn't work for off-centre squares!

    val grid = input.readCharGrid().checkSquare()
    var res = 0

    for ((a, b) in grid.filter { grid[it] == '#' }.pairs()) {
      /*
       project the 2 squares from ab (in fact u only need 1)

       e.g.
            0  1  2  3  4  5
         0  .  .  c2 .  .  .
         1  .  .  .  .  d2 .
         2  .  a  .  .  .  .
         3  .  .  .  b  .  .
         4  c  .  .  .  .  .
         5  .  .  d  .  .  .

       rotating ab 90 degrees swaps dx and dy:
       c  = (a.x - dy, a.y + dx), d  = (b.x - dy, b.y + dx)
       and -90 degrees:
       c2 = (a.x + dy, a.y - dx), d2 = (b.x + dy, b.y - dx)
       ^not required since we'll find abc2d2 with (a,b) = (c2,d2) and the +90 rotation
      */

      val offset = (b - a).rotate90()

      val c = a + offset
      val d = b + offset
      if (grid.inbounds(c) && grid[c] == '#' && grid.inbounds(d) && grid[d] == '#') {
        res++
      }
    }

    // /2 since we counted squares twice with the +90 perpendicular edge
    return res / 2
  }
}
