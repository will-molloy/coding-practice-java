package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P46GoldbachsOtherConjectureTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P46GoldbachsOtherConjectureTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P46GoldbachsOtherConjecture.Java()),
        Arguments.of(new P46GoldbachsOtherConjectureScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void firstOddCompositeNotSumOfPrimeAndTwiceASquare(
      P46GoldbachsOtherConjecture goldbachsOtherConjecture) {
    assertThat(goldbachsOtherConjecture.firstOddCompositeNotSumOfPrimeAndTwiceASquare())
        .isEqualTo(5777);
  }
}
