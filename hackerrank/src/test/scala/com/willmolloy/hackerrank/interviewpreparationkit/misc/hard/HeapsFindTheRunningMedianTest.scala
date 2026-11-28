package com.willmolloy.hackerrank.interviewpreparationkit.misc.hard

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

final class HeapsFindTheRunningMedianTest {

  @Test
  def case0Sorted(): Unit = {
    assertThat(HeapsFindTheRunningMedian(Seq(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)))
      .isEqualTo(Array(1.0, 1.5, 2.0, 2.5, 3.0, 3.5, 4.0, 4.5, 5.0, 5.5))
  }

  @Test
  def case1Unsorted(): Unit = {
    assertThat(HeapsFindTheRunningMedian(Seq(10, 5, 1, 9, 4, 6, 2, 3, 8, 7)))
      .isEqualTo(Array(10.0, 7.5, 5.0, 7.0, 5.0, 5.5, 5.0, 4.5, 5.0, 5.5))
  }

}
