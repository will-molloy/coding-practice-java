package com.willmolloy.geeksforgeeks.interviews.graph;

import java.util.Map;
import java.util.Set;

/**
 * <a
 * href=https://www.geeksforgeeks.org/depth-first-search-or-dfs-for-a-graph/>https://www.geeksforgeeks.org/depth-first-search-or-dfs-for-a-graph/</a>.
 *
 * <p>Bipartite graph problem, colour graph with DFS, O(n + e)
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class DfsCountEvenPairDistances {

  // Colour the graph two colours (a/b) (bipartite)
  // Since num edges = num nodes - 1, number even length paths = count a Choose 2 + count b Choose 2
  public int countEvenLengthPairs(Map<Integer, Set<Integer>> graph) {
    Count count = dfsCount(graph);
    return count.a * (count.a - 1) / 2 + count.b * (count.b - 1) / 2;
  }

  private Count dfsCount(Map<Integer, Set<Integer>> graph) {
    return dfs(graph, new boolean[graph.size()], 1, 0, new Count());
  }

  private Count dfs(
      Map<Integer, Set<Integer>> graph, boolean[] seen, int node, int depth, Count count) {
    if (!seen[node - 1]) {
      seen[node - 1] = true;
      if (depth % 2 == 0) {
        count.a++;
      } else {
        count.b++;
      }
      for (int adjNode : graph.get(node)) {
        dfs(graph, seen, adjNode, depth + 1, count);
      }
    }
    return count;
  }

  /** Colour counts. */
  final class Count {
    int a;
    int b;
  }
}
