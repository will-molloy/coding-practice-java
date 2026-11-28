package com.willmolloy.leetcode.problemset.algorithms.hard;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

/**
 * <a
 * href=https://leetcode.com/problems/shortest-path-visiting-all-nodes>https://leetcode.com/problems/shortest-path-visiting-all-nodes</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P847ShortestPathVisitingAllNodes {

  /**
   * Need bitmask to pass final test on LC. Just a BFS over paths (checking start from each node,
   * until all nodes covered)
   */
  public int shortestPathLength(int[][] adjList) {
    Queue<Path> queue = new ArrayDeque<>();
    Set<Path> seen = new HashSet<>();

    for (int i = 0; i < adjList.length; i++) {
      int bitMask = (1 << i);
      Path p = new Path(bitMask, i, 0);
      queue.add(p);
      seen.add(p);
    }
    while (!queue.isEmpty()) {
      Path path = queue.remove();
      if (path.visitedBitMask == (1 << adjList.length) - 1) {
        return path.length;
      }
      for (int adjNode : adjList[path.node]) {
        int bitMask = path.visitedBitMask | (1 << adjNode);
        Path p = new Path(bitMask, adjNode, path.length + 1);
        if (!seen.contains(p)) {
          queue.add(p);
          seen.add(p);
        }
      }
    }
    return -1;
  }

  /** A BFS path state. */
  private static final class Path {
    final int visitedBitMask;
    final int node;
    final int length;

    Path(int visited, int node, int length) {
      this.visitedBitMask = visited;
      this.node = node;
      this.length = length;
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) {
        return true;
      }
      if (!(o instanceof Path)) {
        return false;
      }
      Path path = (Path) o;
      return visitedBitMask == path.visitedBitMask && node == path.node;
    }

    @Override
    public int hashCode() {
      return Objects.hash(visitedBitMask, node);
    }

    @Override
    public String toString() {
      return "Path{"
          + "visitedBitMask="
          + visitedBitMask
          + ", node="
          + node
          + ", length="
          + length
          + '}';
    }
  }
}
