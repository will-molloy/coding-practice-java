package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P35CircularPrimesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P35CircularPrimesTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P35CircularPrimes.Java()), Arguments.of(new P35CircularPrimesScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void countBelow100(P35CircularPrimes solution) {
    assertThat(solution.numCircularPrimesBelow(100)).isEqualTo(13L);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void countBelow1M(P35CircularPrimes solution) {
    assertThat(solution.numCircularPrimesBelow(1_000_000)).isEqualTo(55L);
  }
}
