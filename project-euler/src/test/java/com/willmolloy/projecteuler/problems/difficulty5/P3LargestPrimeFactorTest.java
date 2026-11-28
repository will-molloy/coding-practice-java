package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P3LargestPrimeFactorTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P3LargestPrimeFactorTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P3LargestPrimeFactor.Java()),
        Arguments.of(new P3LargestPrimeFactorScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void largestPrimeFactor(P3LargestPrimeFactor solution) {
    assertThat(solution.apply(13_195)).isEqualTo(29L);
    assertThat(solution.apply(600_851_475_143L)).isEqualTo(6_857L);
  }
}
