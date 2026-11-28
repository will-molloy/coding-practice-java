package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P40ChampernownesConstantsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P40ChampernownesConstantsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P40ChampernownesConstants.Java()),
        Arguments.of(new P40ChampernownesConstantsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test12thDecimalValue(P40ChampernownesConstants solution) {
    assertThat(solution.apply(Set.of(12))).isEqualTo(1);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test1stx10thx100thx1Kthx10Kthx100Kthx1MthDecimalValue(P40ChampernownesConstants solution) {
    assertThat(solution.apply(Set.of(1, 10, 100, 1_000, 10_000, 100_000, 1_000_000)))
        .isEqualTo(210);
  }
}
