package com.willmolloy.adventofcode.common.extensions

import com.willmolloy.adventofcode.common.datastructures.CharFreq

fun <T> List<List<T>>.transpose(): List<List<T>> {
  val rows = size
  val cols = if (isEmpty()) 0 else first().size

  val transposed = MutableList(cols) { MutableList<T?>(rows) { null } }

  for (row in 0 until rows) {
    for (col in 0 until cols) {
      transposed[col][row] = this[row][col]
    }
  }

  @Suppress("UNCHECKED_CAST")
  return transposed as List<List<T>>
}

fun <T> Iterable<T>.pairs(): List<Pair<T, T>> {
  val list = this.toList()
  return buildList {
    for (i in 0 until list.size) {
      for (j in i + 1 until list.size) {
        add(list[i] to list[j])
      }
    }
  }
}

fun Iterable<Int>.product() = fold(1) { a, b -> a * b }

fun Iterable<Long>.product() = fold(1L) { a, b -> a * b }

fun <T> Iterable<T>.freq(): Map<T, Int> = groupingBy { it }.eachCount()

fun CharSequence.freq(): CharFreq = CharFreq(this)
