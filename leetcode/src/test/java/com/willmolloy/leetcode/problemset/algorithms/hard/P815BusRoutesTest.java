package com.willmolloy.leetcode.problemset.algorithms.hard;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * P815BusRoutesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P815BusRoutesTest {

  private final P815BusRoutes fun = new P815BusRoutes();

  @Test
  void twoBuses() {
    assertThat(fun.numBusesToDestination(new int[][] {{1, 2, 7}, {3, 6, 7}}, 1, 6)).isEqualTo(2);
  }

  @Test
  void notReachable() {
    assertThat(
            fun.numBusesToDestination(
                new int[][] {{7, 12}, {4, 5, 15}, {6}, {15, 19}, {9, 12, 13}}, 15, 12))
        .isEqualTo(-1);
  }

  @Test
  void reachableWithOneBus() {
    assertThat(
            fun.numBusesToDestination(
                new int[][] {{24}, {3, 6, 11, 14, 22}, {1, 23, 24}, {0, 6, 14}, {1, 3, 8, 11, 20}},
                20,
                8))
        .isEqualTo(1);
  }

  @Test
  void fourBuses() {
    assertThat(
            fun.numBusesToDestination(
                new int[][] {{0, 1, 2}, {0, 3, 4}, {2, 5, 6}, {4, 7, 6}}, 0, 7))
        .isEqualTo(2);
  }

  @Test
  void sameStop() {
    assertThat(fun.numBusesToDestination(new int[][] {{0}, {5, 6}}, 5, 5)).isEqualTo(0);
  }
}
