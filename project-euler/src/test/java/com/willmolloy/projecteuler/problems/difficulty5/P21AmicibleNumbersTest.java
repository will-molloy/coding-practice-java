package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P21AmicibleNumbersTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P21AmicibleNumbersTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P21AmicibleNumbers.Java()), Arguments.of(new P21AmicibleNumbersScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sumOfPairsBelow10K(P21AmicibleNumbers amicibleNumbers) {
    assertThat(amicibleNumbers.apply(10_000)).isEqualTo(31_626);
  }
}
