package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P31CoinSumsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P31CoinSumsTest {

  private static final int[] COINS = new int[] {1, 2, 5, 10, 20, 50, 100, 200};

  @Test
  void waysFor5Pence() {
    assertThat(P31CoinSums.waysToCreateAmount(5, COINS)).isEqualTo(4);
  }

  @Test
  void waysFor2Quid() {
    assertThat(P31CoinSums.waysToCreateAmount(200, COINS)).isEqualTo(73682);
  }

  @ParameterizedTest
  @MethodSource
  void scala(int amount, int expectedWays) {
    assertThat(new P31CoinSumsScala().apply(amount)).isEqualTo(expectedWays);
  }

  static Stream<Arguments> scala() {
    return Stream.of(Arguments.of(1, 1), Arguments.of(5, 4), Arguments.of(200, 73682));
  }
}
