package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P6SumSquareDifferenceTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P6SumSquareDifferenceTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P6SumSquareDifference.Java()),
        Arguments.of(new P6SumSquareDifferenceScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void to10(P6SumSquareDifference sumSquareDifference) {
    assertThat(sumSquareDifference.apply(10)).isEqualTo(2640);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void to100(P6SumSquareDifference sumSquareDifference) {
    assertThat(sumSquareDifference.apply(100)).isEqualTo(25_164_150);
  }
}
