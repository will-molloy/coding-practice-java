package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P31NextPermutationTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P31NextPermutationTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P31NextPermutation.Java()), Arguments.of(new P31NextPermutationScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(P31NextPermutation fun) {
    int[] nums = new int[] {1, 2, 3};
    fun.nextPermutation(nums);
    assertThat(nums).asList().containsExactly(1, 3, 2).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(P31NextPermutation fun) {
    int[] nums = new int[] {3, 2, 1};
    fun.nextPermutation(nums);
    assertThat(nums).asList().containsExactly(1, 2, 3).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example3(P31NextPermutation fun) {
    int[] nums = new int[] {1, 1, 5};
    fun.nextPermutation(nums);
    assertThat(nums).asList().containsExactly(1, 5, 1).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void longerExample(P31NextPermutation fun) {
    int[] nums = new int[] {1, 2, 3, 5, 4};
    fun.nextPermutation(nums);
    assertThat(nums).asList().containsExactly(1, 2, 4, 3, 5).inOrder();

    nums = new int[] {1, 5, 8, 4, 7, 6, 5, 3, 1};
    fun.nextPermutation(nums);
    assertThat(nums).asList().containsExactly(1, 5, 8, 5, 1, 3, 4, 6, 7).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void twoElements(P31NextPermutation fun) {
    int[] nums = new int[] {1, 2};
    fun.nextPermutation(nums);
    assertThat(nums).asList().containsExactly(2, 1).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sameElementRepeated(P31NextPermutation fun) {
    int[] nums = new int[] {1, 1};
    fun.nextPermutation(nums);
    assertThat(nums).asList().containsExactly(1, 1).inOrder();

    nums = new int[] {1, 5, 1};
    fun.nextPermutation(nums);
    assertThat(nums).asList().containsExactly(5, 1, 1).inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void descendingOrderWithRepeatedElements(P31NextPermutation fun) {
    int[] nums = new int[] {5, 1, 1};
    fun.nextPermutation(nums);
    assertThat(nums).asList().containsExactly(1, 1, 5).inOrder();
  }
}
