package com.willmolloy.hackerrank.interviewpreparationkit.graphs.hard;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * DfsConnectedCellInAGridTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class DfsConnectedCellInAGridTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new DfsConnectedCellInAGrid.Java()),
        Arguments.of(new DfsConnectedCellInAGridScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sampleTest0TwoRegions(DfsConnectedCellInAGrid solution) {
    assertThat(
            solution.maxRegion(
                new int[][] {
                  {1, 1, 0, 0},
                  {0, 1, 1, 0},
                  {0, 0, 1, 0},
                  {1, 0, 0, 0},
                }))
        .isEqualTo(5);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sampleTest1OneRegion(DfsConnectedCellInAGrid solution) {
    assertThat(
            solution.maxRegion(
                new int[][] {
                  {0, 0, 1, 1},
                  {0, 0, 1, 0},
                  {0, 1, 1, 0},
                  {0, 1, 0, 0},
                  {1, 1, 0, 0},
                }))
        .isEqualTo(8);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sampleTest2TwoRegions(DfsConnectedCellInAGrid solution) {
    assertThat(
            solution.maxRegion(
                new int[][] {
                  {1, 0, 1, 1, 0},
                  {1, 1, 0, 0, 1},
                  {0, 1, 1, 1, 0},
                  {0, 0, 0, 0, 1},
                  {1, 1, 1, 0, 0}
                }))
        .isEqualTo(10);
  }
}
