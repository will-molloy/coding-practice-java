package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P554BrickWallTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P554BrickWallTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P554BrickWall.Java()), Arguments.of(new P554BrickWallScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example(P554BrickWall fun) {
    assertThat(
            fun.leastBricks(
                List.of(
                    List.of(1, 2, 2, 1),
                    List.of(3, 1, 2),
                    List.of(1, 3, 2),
                    List.of(2, 4),
                    List.of(3, 1, 2),
                    List.of(1, 3, 1, 1))))
        .isEqualTo(2);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void crossBrickInEveryRow(P554BrickWall fun) {
    assertThat(fun.leastBricks(List.of(List.of(1), List.of(1), List.of(1)))).isEqualTo(3);
  }
}
