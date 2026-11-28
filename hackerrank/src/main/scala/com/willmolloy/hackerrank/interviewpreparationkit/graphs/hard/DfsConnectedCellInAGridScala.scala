package com.willmolloy.hackerrank.interviewpreparationkit.graphs.hard

final class DfsConnectedCellInAGridScala extends DfsConnectedCellInAGrid {

  override def maxRegion(grid: Array[Array[Int]]): Int = {
    var maxRegionSize = 0
    for (i <- grid.indices; j <- grid(i).indices) {
      if (grid(i)(j) == 1) {
        maxRegionSize = Math.max(maxRegionSize, regionSize(grid, i, j))
      }
    }
    maxRegionSize
  }

  private def regionSize(grid: Array[Array[Int]], row: Int, col: Int): Int = {
    // Region ended if past edge or current node is 0
    if (
      row < 0 || col < 0 || row >= grid.length || col >= grid(row).length || grid(row)(col) == 0
    ) {
      return 0
    }
    // Mark seen
    grid(row)(col) = 0
    // Check all 8 directions recursively
    var size = 1
    for (i <- row - 1 to row + 1; j <- col - 1 to col + 1) {
      size += regionSize(grid, i, j)
    }
    size
  }
}
