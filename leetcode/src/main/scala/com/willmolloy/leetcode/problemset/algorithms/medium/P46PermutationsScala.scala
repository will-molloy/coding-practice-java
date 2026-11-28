package com.willmolloy.leetcode.problemset.algorithms.medium

import scala.collection.mutable.ListBuffer
import scala.jdk.CollectionConverters.*

final class P46PermutationsScala extends P46Permutations {

  override def permute(nums: Array[Int]): java.util.List[java.util.List[Integer]] =
    apply(nums).map(_.map(Int.box).asJava).asJava

  private def apply(nums: Array[Int]): List[List[Int]] = compute(
    nums,
    ListBuffer[collection.Seq[Int]](),
    ListBuffer[Int](),
    ListBuffer[Int]()
  ).map(_.toList).toList

  private def compute(
      a: collection.Seq[Int],
      out: ListBuffer[collection.Seq[Int]],
      temp: ListBuffer[Int],
      skip: ListBuffer[Int]
  ): collection.Seq[collection.Seq[Int]] = {
    if (temp.size == a.length) {
      out += temp.clone
    }

    for (i <- a.indices) {
      if (!skip.contains(i)) {
        temp += a(i)
        skip += i
        compute(a, out, temp, skip)
        temp.remove(temp.size - 1)
        skip.remove(skip.size - 1)
      }
    }
    out
  }
}
