package com.willmolloy.hackerrank.interviewpreparationkit.misc.hard

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

final class TriesContactsTest {

  @Test
  def case0(): Unit = {
    assertThat(TriesContacts(Array("add hack", "add hackerrank", "find hac", "find hak")))
      .isEqualTo(Array(2, 0))
  }

  @Test
  def case1(): Unit = {
    assertThat(
      TriesContacts(
        Array(
          "add s",
          "add ss",
          "add sss",
          "add ssss",
          "add sssss",
          "find s",
          "find ss",
          "find sss",
          "find ssss",
          "find sssss",
          "find ssssss"
        )
      )
    ).isEqualTo(Array(5, 4, 3, 2, 1, 0))
  }

}
