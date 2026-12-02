package com.willmolloy.adventofcode.common.datastructures

/**
 * Frequency of chars backed by [IntArray].
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
class CharFreq private constructor(private val offset: Char, private val freq: IntArray) {

  /** Empty freq of [size] chars starting at [offset], e.g. `CharFreq('a', 26)`. */
  constructor(offset: Char, size: Int) : this(offset, IntArray(size))

  /** Freq of [chars], covering the range from its min to max char. */
  constructor(
    chars: CharSequence,
  ) : this(chars.min(), chars.max() - chars.min() + 1) {
    for (c in chars) {
      this[c]++
    }
  }

  operator fun get(c: Char): Int = freq.getOrElse(c - offset) { 0 }

  operator fun set(c: Char, count: Int) {
    freq[c - offset] = count
  }

  fun isEmpty(): Boolean = freq.all { it == 0 }
}
