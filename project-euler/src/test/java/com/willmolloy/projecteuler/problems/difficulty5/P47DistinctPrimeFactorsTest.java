package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P47DistinctPrimeFactorsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P47DistinctPrimeFactorsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P47DistinctPrimeFactors.Java()),
        Arguments.of(new P47DistinctPrimeFactorsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void firstOfTwoConsecutiveWithTwoDistinctPrimeFactorsEach(
      P47DistinctPrimeFactors distinctPrimeFactors) {
    assertThat(distinctPrimeFactors.firstOfSetWithSizeNAndNDistinctConsecutivePrimeFactors(2))
        .isEqualTo(14);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void firstOfThreeConsecutiveWithThreeDistinctPrimeFactorsEach(
      P47DistinctPrimeFactors distinctPrimeFactors) {
    assertThat(distinctPrimeFactors.firstOfSetWithSizeNAndNDistinctConsecutivePrimeFactors(3))
        .isEqualTo(644);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void firstOfFourConsecutiveWithFourDistinctPrimeFactorsEach(
      P47DistinctPrimeFactors distinctPrimeFactors) {
    assertThat(distinctPrimeFactors.firstOfSetWithSizeNAndNDistinctConsecutivePrimeFactors(4))
        .isEqualTo(134_043);
  }
}
