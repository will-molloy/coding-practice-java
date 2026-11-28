package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P17EnglishNumberLetterCountsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P17EnglishNumberLetterCountsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P17EnglishNumberLetterCounts.Java()),
        Arguments.of(new P17EnglishNumberLetterCountsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void englishNumberLetterCounts(P17EnglishNumberLetterCounts solution) {
    assertThat(solution.apply(1, 5)).isEqualTo(19);
    assertThat(solution.apply(342, 342)).isEqualTo(23);
    assertThat(solution.apply(115, 115)).isEqualTo(20);
    assertThat(solution.apply(1, 1000)).isEqualTo(21124);
  }
}
