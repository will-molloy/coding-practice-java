package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P23NonAbundantSumsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P23NonAbundantSumsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P23NonAbundantSums.Java()), Arguments.of(new P23NonAbundantSumsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void oneTo100(P23NonAbundantSums nonAbundantSums) {
    assertThat(nonAbundantSums.apply(100)).isEqualTo(2766);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void allPositiveIntegers(P23NonAbundantSums nonAbundantSums) {
    assertThat(nonAbundantSums.apply(28_123)).isEqualTo(4_179_871);
  }
}
