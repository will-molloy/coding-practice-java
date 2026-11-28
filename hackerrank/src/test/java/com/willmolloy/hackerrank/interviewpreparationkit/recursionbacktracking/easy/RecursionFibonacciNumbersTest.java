package com.willmolloy.hackerrank.interviewpreparationkit.recursionbacktracking.easy;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * RecursionFibonacciNumbersTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class RecursionFibonacciNumbersTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new RecursionFibonacciNumbers.Java()),
        Arguments.of(new RecursionFibonacciNumbersScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void negativeInput(RecursionFibonacciNumbers solution) {
    assertThrows(IllegalArgumentException.class, () -> solution.fibonacci(-1));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void zero(RecursionFibonacciNumbers solution) {
    assertThat(solution.fibonacci(0)).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void testCase0(RecursionFibonacciNumbers solution) {
    assertThat(solution.fibonacci(25)).isEqualTo(75_025);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void testCase1(RecursionFibonacciNumbers solution) {
    assertThat(solution.fibonacci(30)).isEqualTo(832_040);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void testCase2(RecursionFibonacciNumbers solution) {
    assertThat(solution.fibonacci(5)).isEqualTo(5);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void testCase3(RecursionFibonacciNumbers solution) {
    assertThat(solution.fibonacci(27)).isEqualTo(196_418);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void testCase4(RecursionFibonacciNumbers solution) {
    assertThat(solution.fibonacci(12)).isEqualTo(144);
  }
}
