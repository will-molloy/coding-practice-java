package com.willmolloy.hackerrank.interviewpreparationkit.sorting.easy

final class BubbleSortCountSwapsScala extends BubbleSortCountSwaps {

  override def countSwaps(a: Array[Int]): Int = countSwapsFirstLast(a)._1

  def countSwapsFirstLast(a: Array[Int]): (Int, Int, Int) = { // swaps, first, last
    var swaps = 0
    a.indices foreach (i => {
      i + 1 until a.length foreach (j => {
        if (a(i) > a(j)) {
          val temp = a(i)
          a(i) = a(j)
          a(j) = temp
          swaps += 1
        }
      })
    })
    (swaps, a.head, a.last)
  }
}
