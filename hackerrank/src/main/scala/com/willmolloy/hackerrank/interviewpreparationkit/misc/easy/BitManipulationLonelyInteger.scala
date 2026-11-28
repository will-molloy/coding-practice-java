package com.willmolloy.hackerrank.interviewpreparationkit.misc.easy

/**
 * [[https://www.hackerrank.com/challenges/ctci-lonely-integer/problem]].
 */
object BitManipulationLonelyInteger {

  def apply(nums: Array[Int]): Int = nums reduce (_ ^ _)
}
