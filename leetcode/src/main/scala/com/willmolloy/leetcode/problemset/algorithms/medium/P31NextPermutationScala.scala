package com.willmolloy.leetcode.problemset.algorithms.medium

/**
 * Created by Will on 10/02/2019
 *
 * Description: Find the next permutation (with constant extra space - in place)
 *
 * Runtime: O(n)
 *
 * External links: https://leetcode.com/problems/next-permutation/
 */
final class P31NextPermutationScala extends P31NextPermutation {

  // Algorithm is based on maths (lexicographical order) not much else to improve on it ...
  // really the problem is about coding it up ...
  override def nextPermutation(nums: Array[Int]): Unit = {
    // Find increasing pair; take left most of the pair (swap a)
    var a = nums.length - 1
    while (a > 0 && nums(a) <= nums(a - 1)) {
      a -= 1
    }
    a -= 1 // if nums is descending order then, a = -1

    // Find first element from right greater than swap a (swap b)
    var b = nums.length - 1
    if (a >= 0) {
      while (b >= 0 && nums(b) <= nums(a)) {
        b -= 1
      }
      swap(nums, a, b)
    }

    // Reverse from increasing pair
    reverse(nums, a + 1)
  }

  private def swap(nums: Array[Int], a: Int, b: Int): Unit = {
    val saved = nums(a)
    nums(a) = nums(b)
    nums(b) = saved
  }

  private def reverse(nums: Array[Int], start: Int): Unit = {
    var i = nums.length - 1
    var j = start
    while (i > j) {
      swap(nums, i, j)
      i -= 1
      j += 1
    }
  }
}
