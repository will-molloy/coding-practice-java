package com.willmolloy.projecteuler.problems.difficulty25;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.projecteuler.problems.difficulty10.P81PathSumTwoWaysTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P83PathSumFourWaysTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P83PathSumFourWaysTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P83PathSumFourWays.Java()), Arguments.of(new P83PathSumFourWaysScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test5x5Matrix(P83PathSumFourWays solution) {
    assertThat(solution.shortestPath(P81PathSumTwoWaysTest.get5x5Matrix())).isEqualTo(2297);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test80x80Matrix(P83PathSumFourWays solution) {
    assertThat(solution.shortestPath(P81PathSumTwoWaysTest.get80x80Matrix())).isEqualTo(425_185);
  }
}
