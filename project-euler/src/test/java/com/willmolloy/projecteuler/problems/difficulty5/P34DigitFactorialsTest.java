package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P34DigitFactorialsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P34DigitFactorialsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P34DigitFactorials.TestAllDigits()),
        Arguments.of(new P34DigitFactorials.TestDigitPermutations()),
        Arguments.of(new P34DigitFactorialsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void allNumbers(P34DigitFactorials solution) {
    assertThat(solution.sum()).isEqualTo(40730L);
  }
}
