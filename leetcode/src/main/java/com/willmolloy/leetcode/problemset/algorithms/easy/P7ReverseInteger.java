package com.willmolloy.leetcode.problemset.algorithms.easy;

/**
 * <a
 * href=https://leetcode.com/problems/reverse-integer>https://leetcode.com/problems/reverse-integer</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P7ReverseInteger {

  int reverse(int x);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n) (num digits in n)
   */
  final class Java implements P7ReverseInteger {

    @Override
    public int reverse(int x) {
      int out = 0;
      boolean neg = x < 0;
      if (neg) {
        x *= -1;
      }

      while (x > 0) {
        int lowestDigit = x % 10;
        int newOut = out * 10 + lowestDigit;

        // Overflow check
        if ((newOut - lowestDigit) / 10 != out) {
          return 0;
        }
        out = newOut;
        x /= 10;
      }

      return neg ? out * -1 : out;
    }
  }
}
