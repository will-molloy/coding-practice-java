package com.willmolloy.leetcode.problemset.algorithms.medium

final class P347TopKFrequentElementsScala extends P347TopKFrequentElements {

  override def topKFrequent(nums: Array[Int], k: Int): Array[Int] =
    topKFrequentScala(nums, k).toArray

  // Beats 100% !
  private def topKFrequentScala(nums: Array[Int], k: Int): List[Int] = {
    nums.groupBy(identity).toList.sortBy(-_._2.length).map(_._1).take(k)
  }
}
