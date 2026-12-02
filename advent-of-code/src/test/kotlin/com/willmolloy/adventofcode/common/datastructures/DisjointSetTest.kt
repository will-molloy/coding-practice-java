package com.willmolloy.adventofcode.common.datastructures

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

/**
 * Unit tests for [DisjointSet].
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
internal class DisjointSetTest {

  @Test
  fun testUnion() {
    val set = DisjointSet(2)

    assertThat(set.union(0, 1)).isTrue()
    assertThat(set.union(1, 0)).isFalse()
  }

  @Test
  fun testFind() {
    val set = DisjointSet(5)
    set.union(0, 1)
    set.union(2, 3)
    set.union(1, 3)

    assertThat((0..4).map { set.find(it) }).containsExactly(0, 0, 0, 0, 4).inOrder()
  }

  @Test
  fun testSize() {
    val set = DisjointSet(5)
    set.union(0, 1)
    set.union(2, 3)
    set.union(1, 3)

    assertThat((0..4).map { set.size(it) }).containsExactly(4, 4, 4, 4, 1).inOrder()
  }

  @Test
  fun testSetSizes() {
    val set = DisjointSet(5)
    set.union(0, 1)
    set.union(2, 3)
    set.union(1, 3)

    assertThat(set.setSizes()).containsExactly(4, 1).inOrder()
  }

  @Test
  fun testToString() {
    val set = DisjointSet(4)
    set.union(2, 0)

    assertThat(set.toString()).isEqualTo("[[0, 2], [1], [3]]")
  }
}
