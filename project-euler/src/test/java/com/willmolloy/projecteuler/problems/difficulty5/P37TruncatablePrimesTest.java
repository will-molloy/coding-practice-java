package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P37TruncatablePrimesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P37TruncatablePrimesTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P37TruncatablePrimes.Java()),
        Arguments.of(new P37TruncatablePrimesScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void truncatablePrimesSumTest(P37TruncatablePrimes solution) {
    assertThat(solution.truncatablePrimesSum()).isEqualTo(748317L);
  }
}
