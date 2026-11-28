package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P8LargestProductInASeriesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P8LargestProductInASeriesTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P8LargestProductInASeries.Java()),
        Arguments.of(new P8LargestProductInASeriesScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test4Adjacent(P8LargestProductInASeries largestProductInASeries) {
    assertThat(largestProductInASeries.apply(4)).isEqualTo(5_832L);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test13Adjacent(P8LargestProductInASeries largestProductInASeries) {
    assertThat(largestProductInASeries.apply(13)).isEqualTo(23_514_624_000L);
  }
}
