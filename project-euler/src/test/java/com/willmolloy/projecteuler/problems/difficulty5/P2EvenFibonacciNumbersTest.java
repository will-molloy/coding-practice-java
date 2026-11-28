package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P2EvenFibonacciNumbersTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P2EvenFibonacciNumbersTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P2EvenFibonacciNumbers.Java()),
        Arguments.of(new P2EvenFibonacciNumbersScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void evenFibonacciNumbers(P2EvenFibonacciNumbers solution) {
    assertThat(solution.apply(100)).isEqualTo(44);
    assertThat(solution.apply(4_000_000)).isEqualTo(4_613_732);
  }
}
