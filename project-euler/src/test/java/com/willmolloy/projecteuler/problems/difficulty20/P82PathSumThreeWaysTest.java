package com.willmolloy.projecteuler.problems.difficulty20;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.projecteuler.problems.difficulty10.P81PathSumTwoWaysTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P82PathSumThreeWaysTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P82PathSumThreeWaysTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P82PathSumThreeWays.Java()), Arguments.of(new P82PathSumThreeWaysScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test5x5Matrix(P82PathSumThreeWays solution) {
    assertThat(solution.shortestPath(P81PathSumTwoWaysTest.get5x5Matrix())).isEqualTo(994);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test80x80Matrix(P82PathSumThreeWays solution) {
    assertThat(solution.shortestPath(P81PathSumTwoWaysTest.get80x80Matrix())).isEqualTo(260_324);
  }
}
