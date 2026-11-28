package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P32PandigitalProductsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P32PandigitalProductsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P32PandigitalProducts.Java()),
        Arguments.of(new P32PandigitalProductsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void digits1To3(P32PandigitalProducts solution) {
    assertThat(solution.pandigitalProductsSum(3)).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void digits1To5(P32PandigitalProducts solution) {
    // 13 * 4 = 52
    assertThat(solution.pandigitalProductsSum(5)).isEqualTo(52);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void digits1To9(P32PandigitalProducts solution) {
    // 39 * 186 = 7254, and few others
    assertThat(solution.pandigitalProductsSum(9)).isEqualTo(45228);
  }
}
