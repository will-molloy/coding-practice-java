package com.willmolloy.hackerrank.interviewpreparationkit.stacksqueues.medium

import scala.collection.mutable

object QueuesATaleOfTwoStacksScala {

  def solve(in: Iterator[String]): Array[String] = {
    val out = new mutable.ArrayBuffer[String]
    val queue = new QueuesATaleOfTwoStacksScala[Int]
    in.foreach(line => {
      val nums = line.split(" ").map(_.toInt)
      nums(0) match {
        case 1 => queue.enqueue(nums(1))
        case 2 => queue.dequeue()
        case 3 => out += queue.peek().toString
      }
    })
    out.toArray
  }
}

/** Queue built from two stacks. */
final class QueuesATaleOfTwoStacksScala[T] {
  private val stack1 = new mutable.Stack[T]
  private val stack2 = new mutable.Stack[T]

  def enqueue(in: T): Unit = stack1.push(in)

  def dequeue(): T = {
    transfer()
    stack2.pop()
  }

  def peek(): T = {
    transfer()
    stack2.head
  }

  private def transfer(): Unit = {
    if (stack2.isEmpty) {
      stack2.pushAll(stack1)
      stack1.clear()
    }
  }
}
