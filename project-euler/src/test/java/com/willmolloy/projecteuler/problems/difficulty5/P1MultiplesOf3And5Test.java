package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P1MultiplesOf3And5Test.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P1MultiplesOf3And5Test {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P1MultiplesOf3And5.Java()), Arguments.of(new P1MultiplesOf3And5Scala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void multiplesOf3And5(P1MultiplesOf3And5 solution) {
    assertThat(solution.solve(10)).isEqualTo(23);
    assertThat(solution.solve(1_000)).isEqualTo(233_168);
  }
}
