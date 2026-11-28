package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P36DoubleBasePalindromesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P36DoubleBasePalindromesTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P36DoubleBasePalindromes.Java()),
        Arguments.of(new P36DoubleBasePalindromesScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sumBelow1M(P36DoubleBasePalindromes solution) {
    assertThat(solution.doubleBasePalindromeSum(1_000_000)).isEqualTo(872187);
  }
}
