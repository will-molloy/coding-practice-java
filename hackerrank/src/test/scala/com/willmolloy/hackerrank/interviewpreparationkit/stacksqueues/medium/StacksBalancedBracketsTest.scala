package com.willmolloy.hackerrank.interviewpreparationkit.stacksqueues.medium

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

final class StacksBalancedBracketsTest {

  @Test
  def case0(): Unit = {
    assertThat(StacksBalancedBrackets(Array("{[()]}", "{[(])}", "{{[[(())]]}}")))
      .isEqualTo(Array(true, false, true))
  }

  @Test
  def case1(): Unit = {
    assertThat(
      StacksBalancedBrackets(
        Array("{()[][{}]}", "({}{[]})({)}", "()[]", "[()][{}]{[({})[]]}", "((){)}")
      )
    )
      .isEqualTo(Array(true, false, true, true, false))
  }

}
