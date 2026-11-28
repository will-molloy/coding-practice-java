package com.willmolloy.geeksforgeeks.problems.medium;

/**
 * <a
 * href=https://www.geeksforgeeks.org/find-number-of-islands/>https://www.geeksforgeeks.org/find-number-of-islands/</a>.
 *
 * <p><a
 * href=https://www.geeksforgeeks.org/find-length-largest-region-boolean-matrix/>https://www.geeksforgeeks.org/find-length-largest-region-boolean-matrix/</a>
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class FindNumberOfIslands {

  private FindNumberOfIslands() {}

  // For Biggest region just add size field, reset in loop, update in dfs when node == 1
  static int findIsland(int[][] a, int n, int m) {
    int count = 0;
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < m; j++) {
        if (a[i][j] == 1) {
          count++;
          markIsland(a, i, j, n, m);
        }
      }
    }
    return count;
  }

  // dfs
  private static void markIsland(int[][] a, int i, int j, int n, int m) {
    if (a[i][j] == 1) {
      a[i][j] = 0;

      markLeftAndRight(a, i, j, n, m);
      // Up
      if (i > 0) {
        markIsland(a, i - 1, j, n, m);
        // Diagonals
        markLeftAndRight(a, i - 1, j, n, m);
      }
      // Down
      if (i < n - 1) {
        markIsland(a, i + 1, j, n, m);
        // Diagonals
        markLeftAndRight(a, i + 1, j, n, m);
      }
    }
  }

  private static void markLeftAndRight(int[][] a, int i, int j, int n, int m) {
    // Left
    if (j > 0) {
      markIsland(a, i, j - 1, n, m);
    }
    // Right
    if (j < m - 1) {
      markIsland(a, i, j + 1, n, m);
    }
  }
}
