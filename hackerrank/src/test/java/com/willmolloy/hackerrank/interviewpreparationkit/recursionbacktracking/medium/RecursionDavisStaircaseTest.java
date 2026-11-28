package com.willmolloy.hackerrank.interviewpreparationkit.recursionbacktracking.medium;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * RecursionDavisStaircaseTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class RecursionDavisStaircaseTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new RecursionDavisStaircase.Java()),
        Arguments.of(new RecursionDavisStaircaseScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void negativeInput(RecursionDavisStaircase solution) {
    assertThrows(IllegalArgumentException.class, () -> solution.stepPerms(-1));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void zeroStairs(RecursionDavisStaircase solution) {
    assertThat(solution.stepPerms(0)).isEqualTo(1);
  }

  @ParameterizedTest(name = "{0}, stairs = {1}, expectedWaysToClimb = {2}")
  @MethodSource("input")
  void oneStair(RecursionDavisStaircase solution, int stairs, int expectedWaysToClimb) {
    assertThat(solution.stepPerms(stairs)).isEqualTo(expectedWaysToClimb);
  }

  static Stream<Arguments> input() {
    return solutions()
        .flatMap(solution ->
            Stream.of(
                Arguments.of(solution.get()[0], 1, 1),
                Arguments.of(solution.get()[0], 2, 2),
                Arguments.of(solution.get()[0], 3, 4),
                Arguments.of(solution.get()[0], 4, 7),
                Arguments.of(solution.get()[0], 5, 13),
                Arguments.of(solution.get()[0], 7, 44)));
  }
}
