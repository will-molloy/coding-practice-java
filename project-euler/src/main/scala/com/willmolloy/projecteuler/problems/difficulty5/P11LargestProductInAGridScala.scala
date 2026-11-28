package com.willmolloy.projecteuler.problems.difficulty5

import scala.jdk.CollectionConverters.*
import scala.math.max

/**
 * In the 20×20 grid below, four numbers along a diagonal line have been marked in red.
 *
 * The product of these numbers is 26 × 63 × 78 × 14 = 1788696.
 *
 * What is the greatest product of four adjacent numbers in the same direction (up, down, left,
 * right, or diagonally) in the 20×20 grid?
 */
final class P11LargestProductInAGridScala extends P11LargestProductInAGrid {

  override def apply(grid: java.util.List[java.util.List[java.lang.Long]], numAdjacent: Int): Long =
    all(grid.asScala.map(_.asScala.map(_.longValue).toArray).toArray, numAdjacent)

  def all(grid: Array[Array[Long]], adj: Int): Long =
    max(max(leftOrRight(grid, adj), upOrDown(grid, adj)), diagonal(grid, adj))

  def upOrDown(grid: Array[Array[Long]], adj: Int): Long = leftOrRight(grid.transpose, adj)

  def diagonal(grid: Array[Array[Long]], adj: Int): Long =
    max(downSlope(grid, adj), upSlope(grid, adj))

  def downSlope(grid: Array[Array[Long]], adj: Int): Long = {
    val startingPairs =
      (0 to grid.length - adj).map(i => (i, 0)) ++ (1 to grid.length - adj).map(j => (0, j))
    val downSlopes = startingPairs.map { case (i, j) =>
      (0 until grid.length - max(i, j))
        .map(k => grid(i + k)(j + k))
        .toArray
    }.toArray
    leftOrRight(downSlopes, adj)
  }

  def upSlope(grid: Array[Array[Long]], adj: Int): Long = {
    val startingPairs = (adj - 1 until grid.length).map(i => (i, 0)) ++ (1 to grid.length - adj)
      .map(j => (grid.length - 1, j))
    val upSlopes = startingPairs.map { case (i, j) =>
      (0 until grid.length - max(grid.length - 1 - i, j))
        .map(k => grid(i - k)(j + k))
        .toArray
    }.toArray
    leftOrRight(upSlopes, adj)
  }

  def leftOrRight(grid: Array[Array[Long]], adj: Int): Long =
    grid.map(_.sliding(adj).map(_.product).max).max
}
