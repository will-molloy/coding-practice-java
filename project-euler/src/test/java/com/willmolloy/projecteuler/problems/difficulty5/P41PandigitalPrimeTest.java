package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P41PandigitalPrimeTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P41PandigitalPrimeTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P41PandigitalPrime.Java()), Arguments.of(new P41PandigitalPrimeScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void largestPandigitalPrime(P41PandigitalPrime solution) {
    assertThat(solution.largestPandigitalPrime()).isEqualTo(7652413);
  }
}
