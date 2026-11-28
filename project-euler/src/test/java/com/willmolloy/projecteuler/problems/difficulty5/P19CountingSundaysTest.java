package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P19CountingSundaysTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P19CountingSundaysTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P19CountingSundays.Java()), Arguments.of(new P19CountingSundaysScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void firstOfMonthDuring21stCentury(P19CountingSundays solution) {
    assertThat(
            solution.onFirstOfMonth(
                LocalDateTime.of(1901, Month.JANUARY, 1, 0, 0),
                LocalDateTime.of(2000, Month.DECEMBER, 31, 0, 0)))
        .isEqualTo(171);
  }
}
