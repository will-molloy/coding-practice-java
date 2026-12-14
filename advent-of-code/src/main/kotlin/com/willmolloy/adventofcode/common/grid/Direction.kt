package com.willmolloy.adventofcode.common.grid

/**
 * 2D direction.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT,
  LEFT_UP,
  RIGHT_UP,
  LEFT_DOWN,
  RIGHT_DOWN;

  fun opposite(): Direction =
    when (this) {
      UP -> DOWN
      DOWN -> UP
      LEFT -> RIGHT
      RIGHT -> LEFT
      LEFT_UP -> RIGHT_DOWN
      RIGHT_UP -> LEFT_DOWN
      LEFT_DOWN -> RIGHT_UP
      RIGHT_DOWN -> LEFT_UP
    }

  companion object {
    @JvmStatic fun straight(): List<Direction> = listOf(UP, DOWN, LEFT, RIGHT)

    @JvmStatic fun straightAndDiagonal(): List<Direction> = entries
  }
}
