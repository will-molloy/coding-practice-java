package com.willmolloy.leetcode.problemset.algorithms.medium;

/**
 * <a
 * href=https://leetcode.com/problems/divide-two-integers>https://leetcode.com/problems/divide-two-integers</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P29DivideTwoIntegers {

  int divide(int dividend, int divisor);

  /**
   * Java solution.
   *
   * <p>Runtime: TODO O()
   */
  final class Java implements P29DivideTwoIntegers {

    @Override
    public int divide(int dividend, int divisor) {
      if (dividend == Integer.MIN_VALUE && divisor == -1) {
        // overflow case
        return Integer.MAX_VALUE;
      }
      return dividend / divisor;
    }
  }
}
