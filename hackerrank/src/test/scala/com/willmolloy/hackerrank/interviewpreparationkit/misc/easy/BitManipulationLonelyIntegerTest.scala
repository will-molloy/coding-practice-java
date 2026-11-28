package com.willmolloy.hackerrank.interviewpreparationkit.misc.easy

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

final class BitManipulationLonelyIntegerTest {

  @Test
  def case0(): Unit = {
    assertThat(BitManipulationLonelyInteger(Array(1))).isEqualTo(1)
  }

  @Test
  def case1(): Unit = {
    assertThat(BitManipulationLonelyInteger(Array(1, 1, 2))).isEqualTo(2)
  }

  @Test
  def case2(): Unit = {
    assertThat(BitManipulationLonelyInteger(Array(0, 0, 1, 2, 1))).isEqualTo(2)
  }

  @Test
  def case3(): Unit = {
    assertThat(BitManipulationLonelyInteger(Array(4, 9, 95, 93, 57, 4, 57, 93, 9))).isEqualTo(95)
  }

}
