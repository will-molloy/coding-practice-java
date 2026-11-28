package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.Optional;
import java.util.stream.Stream;
import org.apache.commons.lang3.tuple.Triple;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P9SpecialPythagoreanTripletTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P9SpecialPythagoreanTripletTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P9SpecialPythagoreanTriplet.Java()),
        Arguments.of(new P9SpecialPythagoreanTripletScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void noSolution(P9SpecialPythagoreanTriplet solution) {
    assertThat(solution.apply(3)).isEqualTo(Optional.empty());
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void perimeterOf12(P9SpecialPythagoreanTriplet solution) {
    assertThat(solution.apply(12)).isEqualTo(Optional.of(Triple.of(3, 4, 5)));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void perimeterOf1000(P9SpecialPythagoreanTriplet solution) {
    assertThat(solution.apply(1000)).isEqualTo(Optional.of(Triple.of(200, 375, 425)));
  }
}
