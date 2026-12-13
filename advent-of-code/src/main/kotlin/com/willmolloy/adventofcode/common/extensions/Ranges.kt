package com.willmolloy.adventofcode.common.extensions

import kotlin.math.max
import kotlin.math.min

val IntRange.size: Int
  get() = if (isEmpty()) 0 else last - first + 1

val LongRange.size: Long
  get() = if (isEmpty()) 0 else last - first + 1

fun IntRange.span(other: IntRange): IntRange = min(first, other.first)..max(last, other.last)

fun LongRange.span(other: LongRange): LongRange = min(first, other.first)..max(last, other.last)

fun LongRange.atLeast(min: Long): LongRange = first.coerceAtLeast(min)..last

fun LongRange.atMost(max: Long): LongRange = first..last.coerceAtMost(max)

/** Merges overlapping and adjacent ranges. */
fun List<LongRange>.merge(): List<LongRange> {
  val sorted = sortedBy { it.first }
  val merged = mutableListOf<LongRange>()

  for (range in sorted) {
    if (merged.isNotEmpty() && range.first <= merged.last().last + 1) {
      // overlapping case
      // the +1 means adjacent ranges will be merged too, e.g. [3,5] and [6,10] -> [3,10]
      merged[merged.lastIndex] = merged.last().span(range)
    } else {
      // non-overlapping case
      merged.add(range)
    }
  }
  return merged
}
