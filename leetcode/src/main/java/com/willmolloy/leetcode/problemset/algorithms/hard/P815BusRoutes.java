package com.willmolloy.leetcode.problemset.algorithms.hard;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * <a href=https://leetcode.com/problems/bus-routes>https://leetcode.com/problems/bus-routes</a>.
 *
 * <p>Example: Input: routes = [[1, 2, 7], [3, 6, 7]] S = 1 T = 6 Output: 2 Explanation: The best
 * strategy is take the first bus to the bus stop 7, then take the second bus to the bus stop 6.
 *
 * <p>O(n) (stops)
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P815BusRoutes {

  // Build AdjList -> BFS
  // Using Maps instead of Lists/Arrays since don't know how many nodes
  // or what order they will be visited
  public int numBusesToDestination(int[][] routes, int source, int target) {
    if (source == target) {
      return 0;
    }
    Map<Integer, Set<Integer>> stopBuses =
        new HashMap<>(); // adjList of stops pointing to their reachable buses
    for (int bus = 0; bus < routes.length; bus++) {
      for (int stop : routes[bus]) {
        stopBuses.computeIfAbsent(stop, v -> new HashSet<>()).add(bus);
      }
    }
    // BFS
    Queue<Integer> stopQueue = new ArrayDeque<>();
    Map<Integer, Integer> visitedStops = new HashMap<>();
    stopQueue.add(source);
    visitedStops.put(source, 0);
    while (!stopQueue.isEmpty()) {
      int stop = stopQueue.remove();
      int busCount = visitedStops.get(stop);
      for (int route : stopBuses.get(stop)) {
        for (int adjStop : routes[route]) {
          if (adjStop == target) {
            return busCount + 1;
          }
          if (!visitedStops.containsKey(adjStop)) {
            stopQueue.add(adjStop);
            visitedStops.put(adjStop, busCount + 1);
          }
        }
        routes[route] = new int[] {}; // clear route, won't revisit these stops
      }
    }
    return -1;
  }
}
