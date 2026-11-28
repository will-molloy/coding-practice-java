package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P7NthPrimeTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P7NthPrimeTest {

  static Stream<Arguments> solutions() {
    return Stream.of(Arguments.of(new P7NthPrime.Java()), Arguments.of(new P7NthPrimeScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test6thPrime(P7NthPrime nthPrime) {
    assertThat(nthPrime.apply(6)).isEqualTo(13);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test10001stPrime(P7NthPrime nthPrime) {
    assertThat(nthPrime.apply(10_001)).isEqualTo(104_743);
  }
}
