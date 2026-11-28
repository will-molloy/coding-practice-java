package com.willmolloy.geeksforgeeks.interviews.graph;

import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

/**
 * <a
 * href=https://www.geeksforgeeks.org/dijkstras-shortest-path-algorithm-greedy-algo-7/>https://www.geeksforgeeks.org/dijkstras-shortest-path-algorithm-greedy-algo-7/</a>.
 *
 * <p>O(e + n log n) with adj List + binary heap (priority queue) O(n^2) with adj Matrix
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class DijkstraShortestPath1ToN {

  // Graph of nodes 1..n
  // edge(i,j) if j = 3i or j = i + 1
  // find shortest dist 1 -> n
  int dijkstra1ToN(int n) {
    int[] dists = new int[n];
    for (int i = 1; i < n; i++) { // 0 to n-1 is not 1 to n must offset later
      dists[i] = Integer.MAX_VALUE;
    }

    Queue<Integer> nodes = new PriorityQueue<>(Comparator.comparingInt(v -> dists[v]));
    nodes.add(0);
    boolean[] seen = new boolean[n];

    while (!nodes.isEmpty()) {
      int node = nodes.remove();
      if (seen[node]) {
        continue;
      }
      seen[node] = true;

      Set<Integer> neighbours = new HashSet<>();

      // 3x
      int node3X = (node + 1) * 3 - 1;
      if (node3X < n) {
        neighbours.add(node3X);
      }
      // +1
      int nodePlus1 = node + 1;
      if (nodePlus1 < n) {
        neighbours.add(nodePlus1);
      }

      for (int adjNode : neighbours) {
        int adjCost = 1 + dists[node];
        dists[adjNode] = Math.min(dists[adjNode], adjCost);
        nodes.add(adjNode);
      }
    }
    return dists[n - 1];
  }
}
