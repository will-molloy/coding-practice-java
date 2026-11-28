package com.willmolloy.projecteuler.problems.difficulty25

import com.willmolloy.projecteuler.problems.difficulty10.P81PathSumTwoWaysScala.shortestPathsDijkstra

import scala.collection.mutable

/**
 * NOTE: This problem is a significantly more challenging version of Problem 81.
 *
 * In the 5 by 5 matrix below, the minimal path sum from the top left to the bottom right, by moving
 * left, right, up, and down, is indicated in bold red and is equal to 2297.
 *
 * {{{
 * (131) 673 234 (103) (18)
 * (201) (96) (342) 965 (150)
 * 630 803 746 (422) (111)
 * 537 699 497 (121) 956
 * 805 732 524 (37) (331)
 * }}}
 *
 * Find the minimal path sum, in matrix.txt (right click and "Save Link/Target As..."), a 31K text
 * file containing a 80 by 80 matrix, from the top left to the bottom right by moving left, right,
 * up, and down.
 */
final class P83PathSumFourWaysScala extends P83PathSumFourWays {

  override def shortestPath(matrix: Array[Array[Int]]): Int = apply(matrix.toIndexedSeq)

  def apply(matrix: Seq[Array[Int]]): Int = {
    val rowColSize = matrix.head.length
    val size = rowColSize * rowColSize
    val adjListWithCosts = Array.fill(size)(mutable.ArrayBuffer[(Int, Int)]())
    val labelled = matrix.flatten.zipWithIndex
    labelled.foreach { case (_, node) =>
      if ((node + 1) % rowColSize != 0) { // right: not on right edge
        adjListWithCosts(node) += labelled(node + 1)
      }
      if ((node + rowColSize) < size) { // down: not in last row
        adjListWithCosts(node) += labelled(node + rowColSize)
      }
      if ((node - rowColSize) > 0) { // up: not in first row
        adjListWithCosts(node) += labelled(node - rowColSize)
      }
      if (node % rowColSize != 0) { // left: not on left edge
        adjListWithCosts(node) += labelled(node - 1)
      }
    }
    // Reusing dijkstra implementation from problem 081
    matrix.head.head + shortestPathsDijkstra(adjListWithCosts.map(_.toVector).toIndexedSeq, 0)
      .ensuring(_.length == size)(size - 1)
  }
}
