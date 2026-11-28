package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P30DigitNPowersTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P30DigitNPowersTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P30DigitNPowers.Java()), Arguments.of(new P30DigitNPowersScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void allNumbers4thPower(P30DigitNPowers digitNPowers) {
    assertThat(digitNPowers.apply(4)).isEqualTo(19_316L);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void allNumbers5thPower(P30DigitNPowers digitNPowers) {
    assertThat(digitNPowers.apply(5)).isEqualTo(443_839L);
  }
}
