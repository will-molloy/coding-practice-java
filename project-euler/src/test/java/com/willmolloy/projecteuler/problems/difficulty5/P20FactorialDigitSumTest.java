package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P20FactorialDigitSumTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P20FactorialDigitSumTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P20FactorialDigitSum.Java()),
        Arguments.of(new P20FactorialDigitSumScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test10Factorial(P20FactorialDigitSum factorialDigitSum) {
    assertThat(factorialDigitSum.apply(10)).isEqualTo(27);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test100Factorial(P20FactorialDigitSum factorialDigitSum) {
    assertThat(factorialDigitSum.apply(100)).isEqualTo(648);
  }
}
