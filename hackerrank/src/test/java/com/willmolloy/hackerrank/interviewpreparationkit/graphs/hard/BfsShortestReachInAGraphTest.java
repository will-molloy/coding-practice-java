package com.willmolloy.hackerrank.interviewpreparationkit.graphs.hard;

import static com.google.common.truth.Truth.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * BfsShortestReachInAGraphTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class BfsShortestReachInAGraphTest {

  private static final int[] EXPECTED_70_NODES_FROM_15 = {
    6, 6, 6, 6, 12, 6, 12, 6, 12, 12, 6, 6, 6, 6, 6, 12, 12, 6, 6, 6, 6, 12, 6, 12, 6, 12, 6, 12,
    12, 12, 12, 6, 12, 12, 6, 12, 12, 6, 12, 6, 12, 6, 12, 12, 6, 6, 12, 6, 6, 6, 6, 12, 12, 12, 12,
    6, 6, 6, 12, 6, 6, 12, 12, 12, 12, 12, 12, 6, 6
  };

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new BfsShortestReachInAGraph.Java()),
        Arguments.of(new BfsShortestReachInAGraphScala()));
  }

  private static int[][] readGraph(String fileName) throws IOException {
    return Files.lines(Path.of("src/test/resources/bfs_shortest_reach/" + fileName))
        .map(line ->
            line.isEmpty()
                ? new int[0]
                : Arrays.stream(line.split(",")).mapToInt(Integer::parseInt).toArray())
        .toArray(int[][]::new);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void list70Node1988Edge(BfsShortestReachInAGraph solution) throws IOException {
    assertThat(solution.bfsAdjList(readGraph("adj_list_70_nodes.txt"), 15))
        .isEqualTo(EXPECTED_70_NODES_FROM_15);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void matrix70Node1988Edge(BfsShortestReachInAGraph solution) throws IOException {
    assertThat(solution.bfsAdjMatrix(readGraph("adj_matrix_70_nodes.txt"), 15))
        .isEqualTo(EXPECTED_70_NODES_FROM_15);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void list4Node2Edge(BfsShortestReachInAGraph solution) {
    assertThat(
            solution.bfsAdjList(
                new int[][] {
                  {1, 2},
                  {0},
                  {0},
                  {}
                },
                0))
        .isEqualTo(new int[] {6, 6, -1});
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void list3Node1Edge(BfsShortestReachInAGraph solution) {
    assertThat(solution.bfsAdjList(new int[][] {{}, {2}, {1}}, 1)).isEqualTo(new int[] {-1, 6});
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void list6Node4Edge(BfsShortestReachInAGraph solution) {
    assertThat(
            solution.bfsAdjList(
                new int[][] {
                  {1, 4},
                  {0, 2},
                  {1, 3},
                  {2},
                  {0},
                  {}
                },
                0))
        .isEqualTo(new int[] {6, 12, 18, 6, -1});
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void matrix4Node2Edge(BfsShortestReachInAGraph solution) {
    assertThat(
            solution.bfsAdjMatrix(
                new int[][] {
                  {0, 1, 1, 0},
                  {1, 0, 0, 0},
                  {1, 0, 0, 0},
                  {0, 0, 0, 0}
                },
                0))
        .isEqualTo(new int[] {6, 6, -1});
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void matrix3Node1Edge(BfsShortestReachInAGraph solution) {
    assertThat(
            solution.bfsAdjMatrix(
                new int[][] {
                  {0, 0, 0},
                  {0, 0, 1},
                  {0, 1, 0}
                },
                1))
        .isEqualTo(new int[] {-1, 6});
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void matrix6Node4Edge(BfsShortestReachInAGraph solution) {
    assertThat(
            solution.bfsAdjMatrix(
                new int[][] {
                  {0, 1, 0, 0, 1, 0},
                  {1, 0, 1, 0, 0, 0},
                  {0, 1, 0, 1, 0, 0},
                  {0, 0, 1, 0, 0, 0},
                  {1, 0, 0, 0, 0, 0},
                  {0, 0, 0, 0, 0, 0}
                },
                0))
        .isEqualTo(new int[] {6, 12, 18, 6, -1});
  }
}
