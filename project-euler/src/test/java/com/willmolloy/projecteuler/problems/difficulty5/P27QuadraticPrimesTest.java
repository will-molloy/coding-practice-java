package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P27QuadraticPrimesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P27QuadraticPrimesTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P27QuadraticPrimes.Java()), Arguments.of(new P27QuadraticPrimesScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void testBothLimits1000(P27QuadraticPrimes solution) {
    assertThat(solution.apply(1000, 1000)).isEqualTo(-59231);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void testALimit999BLimit1000(P27QuadraticPrimes solution) {
    assertThat(solution.apply(999, 1000)).isEqualTo(-59231);
  }
}
