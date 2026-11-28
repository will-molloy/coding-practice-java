package com.willmolloy.hackerrank.interviewpreparationkit.misc.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * PrimalityTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class PrimalityTest {

  static Stream<Arguments> solutions() {
    return Stream.of(Arguments.of(new Primality.Java()), Arguments.of(new PrimalityScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void isPrime(Primality solution) {
    List<Integer> fewPrimes = List.of(1, 2, 3, 31, 33, 156, 901, 3333);
    List<Boolean> expected = List.of(false, true, true, true, false, false, false, false);
    assertThat(fewPrimes.size() == expected.size()).isTrue();
    for (int i = 0; i < fewPrimes.size(); i++) {
      assertThat(solution.primality(fewPrimes.get(i))).isEqualTo(expected.get(i));
    }
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void firstDivisorIsSqrt(Primality solution) {
    assertThat(solution.primality(9)).isFalse();
    assertThat(solution.primality(25)).isFalse();
    assertThat(solution.primality(49)).isFalse();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void legacyCases(Primality solution) {
    assertThat(solution.primality(12)).isFalse();
    assertThat(solution.primality(5)).isTrue();
    assertThat(solution.primality(7)).isTrue();
    assertThat(solution.primality(89)).isTrue();
    assertThat(solution.primality(109)).isTrue();
    assertThat(solution.primality(167)).isTrue();
    assertThat(solution.primality(79)).isTrue();
    assertThat(solution.primality(10)).isFalse();
  }
}
