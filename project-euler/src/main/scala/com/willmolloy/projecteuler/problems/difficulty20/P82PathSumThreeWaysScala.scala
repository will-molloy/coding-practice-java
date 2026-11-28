package com.willmolloy.projecteuler.problems.difficulty20

import com.willmolloy.projecteuler.problems.difficulty10.P81PathSumTwoWaysScala.shortestPathsDijkstra

import scala.collection.mutable

/**
 * NOTE: This problem is a more challenging version of Problem 81.
 *
 * The minimal path sum in the 5 by 5 matrix below, by starting in any cell in the left column and
 * finishing in any cell in the right column, and only moving up, down, and right, is indicated in
 * red and bold; the sum is equal to 994.
 *
 * {{{
 * 131 673 (234) (103) (18)
 * (201) (96) (342) 965 150
 * 630 803 746 422 111
 * 537 699 497 121 956
 * 805 732 524 37 331
 * }}}
 *
 * Find the minimal path sum, in matrix.txt (right click and "Save Link/Target As..."), a 31K text
 * file containing a 80 by 80 matrix, from the left column to the right column.
 */
final class P82PathSumThreeWaysScala extends P82PathSumThreeWays {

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
    }
    val leftNodes = 0 until size filter (_ % rowColSize == 0)
    val flatMatrix = matrix.flatten.toVector
    val adjListWithCostsImmutable = adjListWithCosts.map(_.toVector).toIndexedSeq
    leftNodes
      .map(leftNode => {
        // Reusing dijkstra implementation from problem 081
        val shortest =
          shortestPathsDijkstra(adjListWithCostsImmutable, leftNode).ensuring(_.length == size)
        val shortestToRightNodes = shortest.zipWithIndex.filter { case (_, node) =>
          (node + 1) % rowColSize == 0
        }
        flatMatrix(leftNode) + shortestToRightNodes.minBy(_._1)._1
      })
      .min
  }
}
