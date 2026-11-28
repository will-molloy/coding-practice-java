package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P66PlusOneTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P66PlusOneTest {

  static Stream<Arguments> solutions() {
    return Stream.of(Arguments.of(new P66PlusOne.Java()), Arguments.of(new P66PlusOneScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(P66PlusOne fun) {
    int[] digits = {1, 2, 3};
    assertThat(fun.plusOne(digits)).asList().containsExactly(1, 2, 4).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(P66PlusOne fun) {
    int[] digits = {4, 3, 2, 1};
    assertThat(fun.plusOne(digits)).asList().containsExactly(4, 3, 2, 2).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void overflow(P66PlusOne fun) {
    int[] digits = {1, 0, 9};
    assertThat(fun.plusOne(digits)).asList().containsExactly(1, 1, 0).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void doubleOverflow(P66PlusOne fun) {
    int[] digits = {1, 9, 9};
    assertThat(fun.plusOne(digits)).asList().containsExactly(2, 0, 0).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void overflowCausesIncreaseInLength(P66PlusOne fun) {
    int[] digits = {9, 9, 9};
    assertThat(fun.plusOne(digits)).asList().containsExactly(1, 0, 0, 0).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void overflowBetweenNines(P66PlusOne fun) {
    int[] digits = {9, 8, 9};
    assertThat(fun.plusOne(digits)).asList().containsExactly(9, 9, 0).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void zero(P66PlusOne fun) {
    int[] digits = {0};
    assertThat(fun.plusOne(digits)).asList().containsExactly(1).inOrder();
  }
}
