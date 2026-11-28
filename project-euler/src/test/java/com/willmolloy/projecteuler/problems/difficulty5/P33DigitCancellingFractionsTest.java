package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P33DigitCancellingFractionsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P33DigitCancellingFractionsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P33DigitCancellingFractions.Java()),
        Arguments.of(new P33DigitCancellingFractionsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void nonTrivialFractionsLessThanOneWithTwoDigitsInNumeratorAndDenominator(
      P33DigitCancellingFractions digitCancellingFractions) {
    assertThat(digitCancellingFractions.solve()).isEqualTo(100);
  }
}
