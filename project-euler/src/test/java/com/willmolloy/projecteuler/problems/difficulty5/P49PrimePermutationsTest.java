package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P49PrimePermutationsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P49PrimePermutationsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P49PrimePermutations.Java()),
        Arguments.of(new P49PrimePermutationsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void firstSequenceWithPrimePermutationProperty(P49PrimePermutations solution) {
    assertThat(solution.nInSequenceWithPrimePermutationProperty(1)).isEqualTo("148748178147");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void secondSequenceWithPrimePermutationProperty(P49PrimePermutations solution) {
    assertThat(solution.nInSequenceWithPrimePermutationProperty(2)).isEqualTo("296962999629");
  }
}
