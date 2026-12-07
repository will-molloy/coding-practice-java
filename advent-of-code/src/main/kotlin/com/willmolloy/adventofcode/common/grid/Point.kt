package com.willmolloy.adventofcode.common.grid

/**
 * 2D point.
 *
 * @param x x position (column)
 * @param y y position (row)
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
@JvmRecord
data class Point(val x: Long, val y: Long) {

  constructor(x: Int, y: Int) : this(x.toLong(), y.toLong())

  constructor(x: String, y: String) : this(x.toLong(), y.toLong())

  fun dist(p: Point): Long {
    val dx = p.x - x
    val dy = p.y - y
    // Excluding sqrt to avoid double conversion
    return dx * dx + dy * dy
  }

  fun move(p: Point): Point = this + p

  fun move(dx: Int, dy: Int): Point = Point(x + dx, y + dy)

  fun move(dx: Long, dy: Long): Point = Point(x + dx, y + dy)

  fun move(direction: Direction, d: Int): Point = move(direction, d.toLong())

  @JvmOverloads
  fun move(direction: Direction, d: Long = 1): Point =
    when (direction) {
      Direction.UP -> move(0, -d)
      Direction.DOWN -> move(0, d)
      Direction.LEFT -> move(-d, 0)
      Direction.RIGHT -> move(d, 0)
      Direction.LEFT_UP -> move(-d, -d)
      Direction.RIGHT_UP -> move(d, -d)
      Direction.LEFT_DOWN -> move(-d, d)
      Direction.RIGHT_DOWN -> move(d, d)
    }

  operator fun plus(p: Point): Point = Point(x + p.x, y + p.y)

  operator fun minus(p: Point): Point = Point(x - p.x, y - p.y)

  operator fun times(i: Int): Point = Point(x * i, y * i)

  operator fun div(i: Int): Point = Point(x / i, y / i)

  operator fun unaryMinus(): Point = Point(-x, -y)

  fun rotate90(): Point = Point(-y, x)
}
