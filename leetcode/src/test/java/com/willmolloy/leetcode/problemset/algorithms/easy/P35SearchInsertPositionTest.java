package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P35SearchInsertPositionTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P35SearchInsertPositionTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P35SearchInsertPosition.Java()),
        Arguments.of(new P35SearchInsertPositionScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1EqualToSomeElementOnRight(P35SearchInsertPosition fun) {
    assertThat(fun.searchInsert(new int[] {1, 3, 5, 6}, 5)).isEqualTo(2);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2LeftSide(P35SearchInsertPosition fun) {
    assertThat(fun.searchInsert(new int[] {1, 3, 5, 6}, 2)).isEqualTo(1);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example3NewMax(P35SearchInsertPosition fun) {
    assertThat(fun.searchInsert(new int[] {1, 3, 5, 6}, 7)).isEqualTo(4);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example4NewMin(P35SearchInsertPosition fun) {
    assertThat(fun.searchInsert(new int[] {1, 3, 5, 6}, 0)).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void equalToMin(P35SearchInsertPosition fun) {
    assertThat(fun.searchInsert(new int[] {1, 3, 5}, 1)).isEqualTo(0);
    assertThat(fun.searchInsert(new int[] {1, 2, 3}, 1)).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void equalToMax(P35SearchInsertPosition fun) {
    assertThat(fun.searchInsert(new int[] {1, 3, 5}, 5)).isEqualTo(2);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void equalToSomeElementOnLeft(P35SearchInsertPosition fun) {
    assertThat(fun.searchInsert(new int[] {1, 2, 3, 4, 5, 10}, 2)).isEqualTo(1);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void rightSide(P35SearchInsertPosition fun) {
    assertThat(fun.searchInsert(new int[] {1, 2, 3, 4, 5, 10}, 7)).isEqualTo(5);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void singleElement(P35SearchInsertPosition fun) {
    assertThat(fun.searchInsert(new int[] {1}, 1)).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void between(P35SearchInsertPosition fun) {
    assertThat(fun.searchInsert(new int[] {1, 3}, 2)).isEqualTo(1);
    assertThat(fun.searchInsert(new int[] {1, 3, 5}, 4)).isEqualTo(2);
  }
}
