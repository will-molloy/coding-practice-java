package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P10SummationOfPrimesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P10SummationOfPrimesTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P10SummationOfPrimes.Java()),
        Arguments.of(new P10SummationOfPrimesScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void below10(P10SummationOfPrimes summationOfPrimes) {
    assertThat(summationOfPrimes.apply(10)).isEqualTo(17L);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void below2Million(P10SummationOfPrimes summationOfPrimes) {
    assertThat(summationOfPrimes.apply(2_000_000)).isEqualTo(142_913_828_922L);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void exclusive(P10SummationOfPrimes summationOfPrimes) {
    assertThat(summationOfPrimes.apply(5)).isEqualTo(5L);
  }
}
