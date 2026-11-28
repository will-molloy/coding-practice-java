package com.willmolloy.geeksforgeeks.interviews.graph;

import java.util.LinkedList;

/**
 * <a href=https://www.geeksforgeeks.org/union-find/>https://www.geeksforgeeks.org/union-find/</a>.
 *
 * <p><a href=https://www.geeksforgeeks.org/?p=18516>https://www.geeksforgeeks.org/?p=18516</a>
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class DetectCycleTodoUnionFind {

  // Dfs from each node, therefore account for unreachable nodes (disconnected graph etc.)
  public boolean hasCycle(
      int v, LinkedList<Integer>[] adjList, boolean[] visited, boolean[] explored) {
    for (int i = 0; i < v; i++) {
      if (hasCycleUtil(i, adjList, visited, explored)) {
        return true;
      }
    }
    return false;
  }

  private boolean hasCycleUtil(
      int v, LinkedList<Integer>[] adjList, boolean[] visited, boolean[] explored) {
    if (explored[v]) {
      return true;
    }
    if (visited[v]) {
      return false;
    }
    visited[v] = true;
    explored[v] = true;

    for (int i : adjList[v]) {
      if (hasCycleUtil(i, adjList, visited, explored)) {
        return true;
      }
    }
    explored[v] = false;
    return false;
  }
}
