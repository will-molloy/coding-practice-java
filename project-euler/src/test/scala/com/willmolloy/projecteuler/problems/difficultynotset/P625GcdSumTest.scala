package com.willmolloy.projecteuler.problems.difficultynotset

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.{Disabled, Test}

final class P625GcdSumTest {

  @Test
  def g10(): Unit = {
    assertThat(P625GcdSum()(10)).isEqualTo(BigInt(122))
  }

  @Disabled
  @Test
  def g10Pow11Mod998244353(): Unit = {
    assertThat(P625GcdSum()(BigInt(10).pow(11), 998244353)).isEqualTo(BigInt(-1))
  }

}
