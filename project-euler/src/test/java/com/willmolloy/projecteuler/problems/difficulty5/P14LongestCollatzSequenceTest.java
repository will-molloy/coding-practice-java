package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P14LongestCollatzSequenceTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P14LongestCollatzSequenceTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P14LongestCollatzSequence.Java()),
        Arguments.of(new P14LongestCollatzSequenceScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void startingNumberBelow(P14LongestCollatzSequence longestCollatzSequence) {
    assertThat(longestCollatzSequence.apply(14)).isEqualTo(9L);
    assertThat(longestCollatzSequence.apply(100_000)).isEqualTo(77_031L);
    assertThat(longestCollatzSequence.apply(1_000_000)).isEqualTo(837_799L);
  }
}
