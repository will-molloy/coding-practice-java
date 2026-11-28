package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P48SelfPowersTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P48SelfPowersTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P48SelfPowers.Java()), Arguments.of(new P48SelfPowersScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sumSelfPowers1To10(P48SelfPowers solution) {
    assertThat(solution.lastDigitsOfSelfPowersSumSeries(10, -1)).isEqualTo("10405071317");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sumSelfPowers1To1000Last10Digits(P48SelfPowers solution) {
    assertThat(solution.lastDigitsOfSelfPowersSumSeries(1000, 10)).isEqualTo("9110846700");
  }
}
