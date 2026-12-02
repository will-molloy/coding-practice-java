package com.willmolloy.adventofcode.common.datastructures

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

/**
 * Unit tests for [CharFreq].
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
internal class CharFreqTest {

  @Test
  fun testCounts() {
    val freq = CharFreq("xzxA~")

    assertThat(listOf(freq['x'], freq['y'], freq['z'], freq['A'], freq['~']))
      .containsExactly(2, 0, 1, 1, 1)
      .inOrder()
  }

  @Test
  fun testBuildFromOffset() {
    val freq = CharFreq('a', 26)

    for (c in "zaz") {
      freq[c]++
    }

    assertThat(listOf(freq['a'], freq['m'], freq['z'])).containsExactly(1, 0, 2).inOrder()
  }

  @Test
  fun testSet() {
    val freq = CharFreq("abc")

    freq['b'] = 5

    assertThat(freq['b']).isEqualTo(5)
  }

  @Test
  fun testIsEmpty() {
    val freq = CharFreq("abc")

    assertThat(freq.isEmpty()).isFalse()

    freq['a'] = 0
    freq['b'] = 0
    freq['c'] = 0

    assertThat(freq.isEmpty()).isTrue()
  }

  @Test
  fun testToString() {
    assertThat(CharFreq("baca").toString()).isEqualTo("{a=2, b=1, c=1}")
  }
}
