package com.willmolloy.hackerrank.interviewpreparationkit.dynamicprogramming.hard

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

final class DpCoinChangeTest {

  @Test
  def case0(): Unit = {
    assertThat(DpCoinChange.ways(4, Array(1, 2, 3))).isEqualTo(4)
  }

  @Test
  def case1(): Unit = {
    assertThat(DpCoinChange.ways(10, Array(2, 5, 3, 6))).isEqualTo(5)
  }

  @Test
  def case9LongResult(): Unit = {
    assertThat(
      DpCoinChange.ways(
        250,
        Array(41, 34, 46, 9, 37, 32, 42, 21, 7, 13, 1, 24, 3, 43, 2, 23, 8, 45, 19, 30, 29, 18, 35,
          11)
      )
    ).isEqualTo(15685693751L)
  }

}
