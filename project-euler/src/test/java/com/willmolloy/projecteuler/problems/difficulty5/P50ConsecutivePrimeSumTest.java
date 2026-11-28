package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P50ConsecutivePrimeSumTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P50ConsecutivePrimeSumTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P50ConsecutivePrimeSum.Java()),
        Arguments.of(new P50ConsecutivePrimeSumScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void primeBelow100(P50ConsecutivePrimeSum solution) {
    assertThat(solution.longestConsecutivePrimeSumPrimeResultBelow(100)).isEqualTo(41);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void primeBelow1K(P50ConsecutivePrimeSum solution) {
    assertThat(solution.longestConsecutivePrimeSumPrimeResultBelow(1_000)).isEqualTo(953);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void primeBelow1M(P50ConsecutivePrimeSum solution) {
    assertThat(solution.longestConsecutivePrimeSumPrimeResultBelow(1_000_000)).isEqualTo(997_651);
  }
}
