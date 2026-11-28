package com.willmolloy.hackerrank.interviewpreparationkit.arrays.easy

final class LeftRotationScala extends LeftRotation {

  override def rotLeft(a: Array[Int], d: Int): Array[Int] = {
    (a.indices map (i => a((i + d) % a.length))).toArray
  }
}
