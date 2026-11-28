package com.willmolloy.geeksforgeeks.interviews.graph;

import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * <a
 * href=https://www.geeksforgeeks.org/breadth-first-search-or-bfs-for-a-graph/>https://www.geeksforgeeks.org/breadth-first-search-or-bfs-for-a-graph/</a>.
 *
 * <p>The problem can be solved easier with DFS rather than BFS...
 *
 * <p>DFS/BFS: O(V+E) time complexity. BFS uses more memory however (storing all neighbours).
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class BfsDfsCountShapes {

  // Count number of 'X' shapes in graph, (adjacent 'X's' excluding diagonals)
  int countShapesBfs(String[] graph) {
    Preconditions.checkArgument(
        graph.length > 0 && Arrays.stream(graph).allMatch(s -> s.length() == graph[0].length()));
    return countShapes(graph, graph.length, graph[0].length(), this::bfs);
  }

  int countShapesDfs(String[] graph) {
    Preconditions.checkArgument(
        graph.length > 0 && Arrays.stream(graph).allMatch(s -> s.length() == graph[0].length()));
    return countShapes(graph, graph.length, graph[0].length(), this::dfs);
  }

  private int countShapes(String[] graph, int n, int m, Search search) {
    boolean[][] seen = new boolean[n][m];
    int count = 0;

    // Find 'X's'
    // if not seen up counter and run BFS/DFS on it to make whole shape seen
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < m; j++) {
        if (!seen[i][j] && graph[i].charAt(j) == 'X') {
          count++;
          search.apply(graph, seen, i, j, n, m);
        }
      }
    }
    return count;
  }

  private void bfs(String[] graph, boolean[][] seen, int i, int j, int n, int m) {
    Queue<Node> queue = new ArrayDeque<>();
    queue.add(new Node(i, j));

    while (!queue.isEmpty()) {
      final Node node = queue.remove();
      final int row = node.row;
      final int col = node.col;
      if (seen[row][col] || graph[row].charAt(col) != 'X') {
        continue;
      }
      seen[row][col] = true;

      // Up
      if (row > 0) {
        queue.add(new Node(row - 1, col));
      }
      // Down
      if (row < n - 1) {
        queue.add(new Node(row + 1, col));
      }
      // Left
      if (col > 0) {
        queue.add(new Node(row, col - 1));
      }
      // Right
      if (col < m - 1) {
        queue.add(new Node(row, col + 1));
      }
    }
  }

  private void dfs(String[] graph, boolean[][] seen, int i, int j, int n, int m) {
    if (seen[i][j] || graph[i].charAt(j) != 'X') {
      return;
    }
    seen[i][j] = true;
    // Up
    if (i > 0) {
      dfs(graph, seen, i - 1, j, n, m);
    }
    // Down
    if (i < n - 1) {
      dfs(graph, seen, i + 1, j, n, m);
    }
    // Left
    if (j > 0) {
      dfs(graph, seen, i, j - 1, n, m);
    }
    // Right
    if (j < m - 1) {
      dfs(graph, seen, i, j + 1, n, m);
    }
  }

  /** Search strategy. */
  @FunctionalInterface
  interface Search {
    void apply(String[] graph, boolean[][] seen, int i, int j, int n, int m);
  }

  /** Graph cell. */
  final class Node {
    final int row;
    final int col;

    Node(int row, int col) {
      this.row = row;
      this.col = col;
    }
  }
}
