package com.willmolloy.geeksforgeeks.interviews.graph;

import static com.google.common.truth.Truth.assertThat;

import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

/**
 * DfsCountEvenPairDistancesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class DfsCountEvenPairDistancesTest {

  @Test
  void onePair() {
    Map<Integer, Set<Integer>> graph = Map.of(1, Set.of(2), 2, Set.of(3), 3, Set.of());
    assertThat(new DfsCountEvenPairDistances().countEvenLengthPairs(graph)).isEqualTo(1);
  }

  @Test
  void fourPair() {
    Map<Integer, Set<Integer>> graph =
        Map.of(1, Set.of(2, 3), 2, Set.of(), 3, Set.of(4, 5), 4, Set.of(), 5, Set.of());
    assertThat(new DfsCountEvenPairDistances().countEvenLengthPairs(graph)).isEqualTo(4);
  }
}
