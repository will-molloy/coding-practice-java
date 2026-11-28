package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P26ReciprocalCyclesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P26ReciprocalCyclesTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P26ReciprocalCycles.Java()), Arguments.of(new P26ReciprocalCyclesScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void longestUpTo10(P26ReciprocalCycles reciprocalCycles) {
    assertThat(reciprocalCycles.apply(11)).isEqualTo(7);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void longestUpTo1000(P26ReciprocalCycles reciprocalCycles) {
    assertThat(reciprocalCycles.apply(1000)).isEqualTo(983);
    assertThat(reciprocalCycles.apply(1001)).isEqualTo(983);
  }
}
