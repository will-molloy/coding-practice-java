package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P29DistinctPowersTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P29DistinctPowersTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P29DistinctPowers.Java()), Arguments.of(new P29DistinctPowersScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void between2And5(P29DistinctPowers distinctPowers) {
    assertThat(distinctPowers.apply(2, 5)).isEqualTo(15);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void between2And100(P29DistinctPowers distinctPowers) {
    assertThat(distinctPowers.apply(2, 100)).isEqualTo(9_183);
  }
}
