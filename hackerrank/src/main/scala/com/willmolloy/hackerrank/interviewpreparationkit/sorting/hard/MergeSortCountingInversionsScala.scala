package com.willmolloy.hackerrank.interviewpreparationkit.sorting.hard

object MergeSortCountingInversionsScala {

  final class Functional extends MergeSortCountingInversions {

    private var count = 0L

    override def countInversions(arr: Array[Int]): Long = {
      count = 0L
      mergeSort(arr.toList)
      count
    }

    private def mergeSort(list: List[Int]): List[Int] = {
      val middle = list.length / 2
      if (middle == 0) {
        list
      } else {
        val (a, b) = list.splitAt(middle)
        merge(mergeSort(a), mergeSort(b))
      }
    }

    private def merge(left: List[Int], right: List[Int]): List[Int] = (left, right) match {
      case (_, Nil) => left
      case (Nil, _) => right
      case _ =>
        if (left.head <= right.head) {
          left.head :: merge(left.tail, right)
        } else {
          count += left.count(right.head < _)
          right.head :: merge(left, right.tail)
        }
    }
  }

  final class Procedural extends MergeSortCountingInversions {

    private var count = 0L

    override def countInversions(arr: Array[Int]): Long = {
      count = 0L
      mergeSort(arr, new Array[Int](arr.length), 0, arr.length - 1)
      count
    }

    private def mergeSort(arr: Array[Int], copy: Array[Int], start: Int, end: Int): Unit = {
      if (start < end) {
        val mid = (start + end) / 2
        mergeSort(arr, copy, start, mid)
        mergeSort(arr, copy, mid + 1, end)
        merge(arr, copy, start, mid, end)
      }
    }

    private def merge(arr: Array[Int], copy: Array[Int], start: Int, mid: Int, end: Int): Unit = {
      var i = start
      var left = start
      var right = mid + 1
      (start to end) foreach (i => copy(i) = arr(i))
      while (left <= mid && right <= end) {
        if (copy(left) <= copy(right)) {
          arr(i) = copy(left)
          i += 1
          left += 1
        } else {
          count += mid + 1 - left
          arr(i) = copy(right)
          i += 1
          right += 1
        }
      }
      while (left <= mid) {
        arr(i) = copy(left)
        i += 1
        left += 1
      }
    }
  }
}
