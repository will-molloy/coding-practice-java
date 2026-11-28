package com.willmolloy.hackerrank.interviewpreparationkit.misc.hard

import scala.collection.mutable

/**
 * [[https://www.hackerrank.com/challenges/ctci-find-the-running-median/problem]].
 */
object HeapsFindTheRunningMedian {

  def apply(ints: Seq[Int]): Array[Double] = {
    val medians = new mutable.ArrayBuffer[Double](ints.length)
    val maxHeapLows = new mutable.PriorityQueue[Int]()
    val minHeapHighs = new mutable.PriorityQueue[Int]().reverse
    ints foreach (i => {
      insert(i, maxHeapLows, minHeapHighs)
      rebalance(maxHeapLows, minHeapHighs)
      medians += getMedian(maxHeapLows, minHeapHighs)
    })
    medians.toArray
  }

  private def insert(
      i: Int,
      lows: mutable.PriorityQueue[Int],
      highs: mutable.PriorityQueue[Int]
  ): Unit = {
    // Put into lows as default
    if (lows.isEmpty || i < lows.head) {
      lows += i
    } else {
      highs += i
    }
  }

  private def rebalance(
      lows: mutable.PriorityQueue[Int],
      highs: mutable.PriorityQueue[Int]
  ): Unit = {
    while (Math.abs(lows.size - highs.size) > 1) {
      val lowsLarger = lows.size > highs.size
      val larger = if (lowsLarger) {
        lows
      } else {
        highs
      }
      val smaller = if (lowsLarger) {
        highs
      } else {
        lows
      }
      smaller += larger.dequeue()
    }
  }

  private def getMedian(
      lows: mutable.PriorityQueue[Int],
      highs: mutable.PriorityQueue[Int]
  ): Double = {
    // Median either avg of heads or head of larger heap
    if (lows.size == highs.size) {
      (lows.head + highs.head) / 2d
    } else {
      (if (lows.size > highs.size) {
         lows
       } else {
         highs
       }).head
    }
  }
}
