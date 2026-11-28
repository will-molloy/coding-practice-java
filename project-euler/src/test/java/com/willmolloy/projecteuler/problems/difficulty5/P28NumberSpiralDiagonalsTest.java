package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P28NumberSpiralDiagonalsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P28NumberSpiralDiagonalsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P28NumberSpiralDiagonals.Java()),
        Arguments.of(new P28NumberSpiralDiagonalsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test3x3Spiral(P28NumberSpiralDiagonals numberSpiralDiagonals) {
    assertThat(numberSpiralDiagonals.sumDiagonals(3)).isEqualTo(25);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test5x5Spiral(P28NumberSpiralDiagonals numberSpiralDiagonals) {
    assertThat(numberSpiralDiagonals.sumDiagonals(5)).isEqualTo(101);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test1001x1001spiral(P28NumberSpiralDiagonals numberSpiralDiagonals) {
    assertThat(numberSpiralDiagonals.sumDiagonals(1_001)).isEqualTo(669_171_001);
  }
}
