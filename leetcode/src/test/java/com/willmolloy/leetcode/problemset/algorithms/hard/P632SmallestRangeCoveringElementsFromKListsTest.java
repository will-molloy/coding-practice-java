package com.willmolloy.leetcode.problemset.algorithms.hard;

import static com.google.common.truth.Truth.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * P632SmallestRangeCoveringElementsFromKListsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P632SmallestRangeCoveringElementsFromKListsTest {

  private final P632SmallestRangeCoveringElementsFromKLists fun =
      new P632SmallestRangeCoveringElementsFromKLists();

  @Test
  void threeLists() {
    assertThat(
            fun.smallestRange(
                List.of(List.of(4, 10, 15, 24, 26), List.of(0, 9, 12, 20), List.of(5, 18, 22, 30))))
        .asList()
        .containsExactly(20, 24)
        .inOrder();
  }

  @Test
  void sameFirstElement() {
    assertThat(fun.smallestRange(List.of(List.of(1, 2, 3), List.of(1, 2, 3), List.of(1, 2, 3))))
        .asList()
        .containsExactly(1, 1)
        .inOrder();
  }

  @Test
  void negativeValues() {
    assertThat(fun.smallestRange(List.of(List.of(-5, -1), List.of(0, 10))))
        .asList()
        .containsExactly(-1, 0)
        .inOrder();
  }
}
