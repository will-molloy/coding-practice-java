package com.willmolloy.hackerrank.interviewpreparationkit.sorting.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import scala.Tuple3;

/**
 * BubbleSortCountSwapsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class BubbleSortCountSwapsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new BubbleSortCountSwaps.Java()),
        Arguments.of(new BubbleSortCountSwapsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void noSwapsAlreadySorted(BubbleSortCountSwaps solution) {
    assertThat(solution.countSwaps(new int[] {1, 2, 3})).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void threeSwapsReverseOrder(BubbleSortCountSwaps solution) {
    assertThat(solution.countSwaps(new int[] {3, 2, 1})).isEqualTo(3);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sevenSwapsMustBubbleUpElements(BubbleSortCountSwaps solution) {
    assertThat(solution.countSwaps(new int[] {4, 3, 5, 1, 2})).isEqualTo(7);
  }

  @ParameterizedTest
  @MethodSource
  void scalaFirstLast(int[] input, Tuple3<Integer, Integer, Integer> expected) {
    assertThat(new BubbleSortCountSwapsScala().countSwapsFirstLast(input)).isEqualTo(expected);
  }

  static Stream<Arguments> scalaFirstLast() {
    return Stream.of(
        Arguments.of(new int[] {1, 2, 3}, new Tuple3<>(0, 1, 3)),
        Arguments.of(new int[] {3, 2, 1}, new Tuple3<>(3, 1, 3)));
  }
}
