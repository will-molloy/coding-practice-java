package com.willmolloy.hackerrank.interviewpreparationkit.arrays.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * LeftRotationTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class LeftRotationTest {

  static Stream<Arguments> solutions() {
    return Stream.of(Arguments.of(new LeftRotation.Java()), Arguments.of(new LeftRotationScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void rotateLeft4Times(LeftRotation solution) {
    assertThat(solution.rotLeft(new int[] {1, 2, 3, 4, 5}, 4)).isEqualTo(new int[] {5, 1, 2, 3, 4});
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void rotateLeft10Times(LeftRotation solution) {
    assertThat(
            solution.rotLeft(
                new int[] {
                  41, 73, 89, 7, 10, 1, 59, 58, 84, 77, 77, 97, 58, 1, 86, 58, 26, 10, 86, 51
                },
                10))
        .isEqualTo(
            new int[] {
              77, 97, 58, 1, 86, 58, 26, 10, 86, 51, 41, 73, 89, 7, 10, 1, 59, 58, 84, 77
            });
  }
}
