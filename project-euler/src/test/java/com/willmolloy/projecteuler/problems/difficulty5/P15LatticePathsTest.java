package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.math.BigInteger;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P15LatticePathsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P15LatticePathsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P15LatticePaths.Java()), Arguments.of(new P15LatticePathsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test2x2Grid(P15LatticePaths latticePaths) {
    assertThat(latticePaths.apply(2, 2)).isEqualTo(BigInteger.valueOf(6));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test20x20Grid(P15LatticePaths latticePaths) {
    assertThat(latticePaths.apply(20, 20)).isEqualTo(BigInteger.valueOf(137_846_528_820L));
  }
}
