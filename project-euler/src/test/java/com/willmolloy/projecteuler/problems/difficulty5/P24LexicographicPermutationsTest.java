package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P24LexicographicPermutationsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P24LexicographicPermutationsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P24LexicographicPermutations.Java()),
        Arguments.of(new P24LexicographicPermutationsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void secondFor021(P24LexicographicPermutations solution) {
    assertThat(solution.apply("012", 2)).isEqualTo("021");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void oneMillionthFor0123456789(P24LexicographicPermutations solution) {
    assertThat(solution.apply("0123456789", 1_000_000)).isEqualTo("2783915460");
  }
}
