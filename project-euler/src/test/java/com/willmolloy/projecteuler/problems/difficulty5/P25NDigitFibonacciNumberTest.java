package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P25NDigitFibonacciNumberTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P25NDigitFibonacciNumberTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P25NDigitFibonacciNumber.Java()),
        Arguments.of(new P25NDigitFibonacciNumberScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void indexOfFirstTermWith3Digits(P25NDigitFibonacciNumber nDigitFibonacciNumber) {
    assertThat(nDigitFibonacciNumber.fibIndex(3)).isEqualTo(12);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void indexOfFirstTermWith1000Digits(P25NDigitFibonacciNumber nDigitFibonacciNumber) {
    assertThat(nDigitFibonacciNumber.fibIndex(1000)).isEqualTo(4782);
  }
}
