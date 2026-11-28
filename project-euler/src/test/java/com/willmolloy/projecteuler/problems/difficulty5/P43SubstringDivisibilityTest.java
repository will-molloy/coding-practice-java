package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P43SubstringDivisibilityTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P43SubstringDivisibilityTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P43SubstringDivisibility.Java()),
        Arguments.of(new P43SubstringDivisibilityScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sumAllPandigitalNumbersWithThisProperty(P43SubstringDivisibility solution) {
    assertThat(solution.pandigitalSumWithDivisibility()).isEqualTo(16_695_334_890L);
  }
}
