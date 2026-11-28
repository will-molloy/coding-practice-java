package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.OptionalLong;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P12HighlyDivisibleTriangleNumberTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P12HighlyDivisibleTriangleNumberTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P12HighlyDivisibleTriangleNumber.Java()),
        Arguments.of(new P12HighlyDivisibleTriangleNumberScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void above5Divisors(P12HighlyDivisibleTriangleNumber solution) {
    assertThat(solution.apply(5)).isEqualTo(OptionalLong.of(28));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void above500Divisors(P12HighlyDivisibleTriangleNumber solution) {
    assertThat(solution.apply(500)).isEqualTo(OptionalLong.of(76_576_500));
  }
}
