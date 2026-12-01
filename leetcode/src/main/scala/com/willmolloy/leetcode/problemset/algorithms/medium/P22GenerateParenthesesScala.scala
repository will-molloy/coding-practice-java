package com.willmolloy.leetcode.problemset.algorithms.medium

import scala.collection.mutable.ListBuffer
import scala.jdk.CollectionConverters.*

final class P22GenerateParenthesesScala extends P22GenerateParentheses {

  override def generateParenthesis(n: Int): java.util.List[String] = apply(n).asJava

  private def apply(n: Int): List[String] = {
    require(n > -1)
    compute(ListBuffer[String](), "", 0, 0, 2 * n).toList
  }

  private def compute(
      output: ListBuffer[String],
      temp: String,
      open: Int,
      close: Int,
      size: Int
  ): collection.Seq[String] = {
    if (temp.length == size) {
      output += temp
    }
    if (open < size / 2) {
      compute(output, temp + "(", open + 1, close, size)
    }
    if (close < open) {
      compute(output, temp + ")", open, close + 1, size)
    }
    output
  }
}
