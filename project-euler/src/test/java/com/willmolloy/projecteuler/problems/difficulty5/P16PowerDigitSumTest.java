package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P16PowerDigitSumTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P16PowerDigitSumTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P16PowerDigitSum.Java()), Arguments.of(new P16PowerDigitSumScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void powerDigitSum(P16PowerDigitSum solution) {
    assertThat(solution.apply(2, 15)).isEqualTo(26);
    assertThat(solution.apply(2, 1000)).isEqualTo(1366);
  }
}
