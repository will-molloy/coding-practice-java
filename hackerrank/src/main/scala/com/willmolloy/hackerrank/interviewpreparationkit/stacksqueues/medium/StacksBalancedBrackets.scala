package com.willmolloy.hackerrank.interviewpreparationkit.stacksqueues.medium

import scala.collection.mutable
import scala.util.boundary
import scala.util.boundary.break

/**
 * [[https://www.hackerrank.com/challenges/ctci-balanced-brackets/problem]].
 */
object StacksBalancedBrackets {

  def apply(s: Array[String]): Array[Boolean] = {
    s map isBalancedBrackets
  }

  private def isBalancedBrackets(s: String): Boolean = boundary {
    val stack = new mutable.Stack[Char]
    s.foreach(c => {
      if (isOpen(c)) {
        stack.push(c)
      } else if (isClosed(c) && stack.isEmpty || stack.nonEmpty && !matches(stack.pop(), c)) {
        break(false)
      }
    })
    stack.isEmpty
  }

  private def isOpen(c: Char): Boolean = "([{" contains c

  private def isClosed(c: Char): Boolean = ")]}" contains c

  private def matches(open: Char, closed: Char): Boolean = open match {
    case '(' => closed == ')'
    case '[' => closed == ']'
    case '{' => closed == '}'
  }
}
