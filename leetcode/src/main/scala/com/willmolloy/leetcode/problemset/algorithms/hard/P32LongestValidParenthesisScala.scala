package com.willmolloy.leetcode.problemset.algorithms.hard

/**
 * Created by Will on 16/02/2019
 *
 * Description:
 *
 * Runtime: O(n) with O(n) extra space
 *
 * Quite a few solutions: Brute force (O(n^2)), DP/Stack (O(n) with O(n) space), but also O(1) space
 * (two pointer)
 *
 * External links: https://leetcode.com/problems/longest-valid-parentheses/
 */
final class P32LongestValidParenthesisScala extends P32LongestValidParenthesis {

  import scala.collection.mutable

  override def longestValidParentheses(s: String): Int = {
    val stack = new mutable.Stack[Int]()

    for (i <- 0 until s.length) {
      if (s(i) == '(') {
        stack.push(i) // index of open bracket
      } else {
        if (stack.nonEmpty && s(stack.head) == '(') {
          stack.pop() // remove index of open bracket (now considered valid since we found closed bracket)
        } else {
          stack.push(i) // index of 'invalid' closed bracket
        }
      }
    }

    // stack now contains indices of 'invalid' characters - i.e. those that broke the string from
    // being 'well-formed'
    // find the largest substring
    var best = 0
    var a = s.length
    var b = 0
    while (stack.nonEmpty) {
      b = stack.head
      stack.pop()
      val current = a - b - 1 // -1 since we index from 0
      best = Math.max(best, current)
      a = b
    }
    best = Math.max(best, a)
    best
  }
}
