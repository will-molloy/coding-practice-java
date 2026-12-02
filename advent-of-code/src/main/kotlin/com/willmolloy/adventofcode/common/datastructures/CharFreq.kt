package com.willmolloy.adventofcode.common.datastructures

/**
 * Frequency of chars backed by [IntArray].
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
class CharFreq private constructor(private val offset: Char, private val freq: IntArray) {

  /** Creates an empty freq of [size] chars starting at [offset], e.g. `CharFreq('a', 26)`. */
  constructor(offset: Char, size: Int) : this(offset, IntArray(size))

  /** Creates a freq of [chars], covering the range from its min to max char. */
  @Throws(NoSuchElementException::class)
  constructor(
    chars: CharSequence,
  ) : this(chars.min(), chars.max() - chars.min() + 1) {
    for (c in chars) {
      this[c]++
    }
  }

  /** Returns the count of [c], or 0 if [c] is outside the backing range. */
  operator fun get(c: Char): Int = freq.getOrElse(c - offset) { 0 }

  /** Sets the count of [c]. Negative counts are allowed. */
  @Throws(ArrayIndexOutOfBoundsException::class)
  operator fun set(c: Char, count: Int) {
    freq[c - offset] = count
  }

  fun isEmpty(): Boolean = freq.all { it == 0 }

  override fun toString(): String = buildMap {
    for (i in freq.indices) {
      if (freq[i] != 0) {
        put(offset + i, freq[i])
      }
    }
  }
    .toString()
}
