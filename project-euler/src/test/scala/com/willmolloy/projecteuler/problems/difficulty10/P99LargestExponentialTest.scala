package com.willmolloy.projecteuler.problems.difficulty10

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

import scala.io.Source.fromFile

final class P99LargestExponentialTest {

  private val p99BaseExp = fromFile("src/test/resources/problem_099/p099_base_exp.txt").mkString

  @Test
  def twoNumbers(): Unit = {
    assertThat(P99LargestExponential()(Seq(2 -> 11, 3 -> 7))).isEqualTo(2)
  }

  @Test
  def baseExpTxt(): Unit = {
    assertThat(
      P99LargestExponential()(
        p99BaseExp.split("\n").map(_.split(",").map(_.toInt)).map(a => a(0) -> a(1)).toSeq
      )
    )
      .isEqualTo(709)
  }

}
