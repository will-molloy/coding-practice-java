package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.OptionalInt;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P5SmallestMultipleTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P5SmallestMultipleTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P5SmallestMultiple.Java()), Arguments.of(new P5SmallestMultipleScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void from1to10(P5SmallestMultiple smallestMultiple) {
    assertThat(smallestMultiple.apply(1, 10)).isEqualTo(OptionalInt.of(2520));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void from1to20(P5SmallestMultiple smallestMultiple) {
    assertThat(smallestMultiple.apply(1, 20)).isEqualTo(OptionalInt.of(232_792_560));
  }
}
