package com.willmolloy.leetcode.problemset.algorithms.medium

import scala.collection.mutable.ArrayBuffer

final class P64MinimumPathSumScala extends P64MinimumPathSum {

  // Just dijkstra
  override def minPathSum(grid: Array[Array[Int]]): Int = {
    val m = grid.length
    val n = grid(0).length

    val cost = Array.tabulate(m, n)((_, _) => Int.MaxValue)
    cost(0)(0) = 0

    val set = new ArrayBuffer[Node]
    for (i <- 0 until m; j <- 0 until n) {
      set += Node(i, j)
    }

    while (set.nonEmpty) {
      val node = set.minBy(v => cost(v.row)(v.col))
      set -= node
      // Search down
      if (node.row < m - 1) {
        val downCost = grid(node.row + 1)(node.col)
        val altCost = cost(node.row)(node.col) + downCost
        cost(node.row + 1)(node.col) = Math.min(cost(node.row + 1)(node.col), altCost)
      }
      // Search right
      if (node.col < n - 1) {
        val rightCost = grid(node.row)(node.col + 1)
        val altCost = cost(node.row)(node.col) + rightCost
        cost(node.row)(node.col + 1) = Math.min(cost(node.row)(node.col + 1), altCost)
      }
    }
    grid(0)(0) + cost(m - 1)(n - 1)
  }

  private case class Node(row: Int, col: Int)
}
