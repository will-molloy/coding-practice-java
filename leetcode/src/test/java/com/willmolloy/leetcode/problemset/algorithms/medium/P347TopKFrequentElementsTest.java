package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;
import static com.willmolloy.testlib.CartesianProduct.cartesianProduct;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P347TopKFrequentElementsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P347TopKFrequentElementsTest {

  @ParameterizedTest
  @MethodSource
  void examples(P347TopKFrequentElements p347, int[] nums, int k, List<Integer> expected) {
    assertThat(p347.topKFrequent(nums, k)).asList().containsExactlyElementsIn(expected);
  }

  static Stream<Arguments> examples() {
    return cartesianProduct(solutions(), examplesArgs());
  }

  static Stream<Arguments> examplesArgs() {
    return Stream.of(
        Arguments.of(new int[] {1, 1, 1, 2, 2, 3}, 2, List.of(1, 2)),
        Arguments.of(new int[] {1}, 1, List.of(1)),
        Arguments.of(new int[] {1, 2}, 2, List.of(1, 2)));
  }

  static Stream<P347TopKFrequentElements> solutions() {
    return Stream.of(new P347TopKFrequentElements.Java(), new P347TopKFrequentElementsScala());
  }
}
