package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P136SingleNumberTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P136SingleNumberTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P136SingleNumber.Java()), Arguments.of(new P136SingleNumberScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(P136SingleNumber fun) {
    assertThat(fun.singleNumber(new int[] {2, 2, 1})).isEqualTo(1);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(P136SingleNumber fun) {
    assertThat(fun.singleNumber(new int[] {4, 1, 2, 1, 2})).isEqualTo(4);
  }
}
