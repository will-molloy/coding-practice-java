package com.willmolloy.geeksforgeeks.interviews.graph;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * DijkstraShortestPath1ToNTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class DijkstraShortestPath1ToNTest {

  private final DijkstraShortestPath1ToN dijkstra = new DijkstraShortestPath1ToN();

  // 1 -> 3 -> 4
  @Test
  void n4() {
    assertThat(dijkstra.dijkstra1ToN(4)).isEqualTo(2);
  }

  // 1 -> 3 -> 9
  @Test
  void n9() {
    assertThat(dijkstra.dijkstra1ToN(9)).isEqualTo(2);
  }

  // 1 -> 3 -> 4 -> 12 -> 13 -> 14 -> 42
  @Test
  void n42() {
    assertThat(dijkstra.dijkstra1ToN(42)).isEqualTo(6);
  }

  // 1 -> 3 -> 4 -> 12 -> 13 -> 14 -> 42 -> 43 -> 44
  @Test
  void n44() {
    assertThat(dijkstra.dijkstra1ToN(44)).isEqualTo(8);
  }
}
