package com.willmolloy.projecteuler.problems.difficulty5;

import java.math.BigInteger;

/**
 * <a href=https://projecteuler.net/problem=16>https://projecteuler.net/problem=16</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P16PowerDigitSum {

  int apply(int base, int exp);

  /**
   * Java solution.
   *
   * <p>Runtime: O(b ^ e)
   */
  final class Java implements P16PowerDigitSum {

    @Override
    public int apply(int base, int exp) {
      return BigInteger.valueOf(base)
          .pow(exp)
          .toString()
          .chars()
          .map(Character::getNumericValue)
          .sum();
    }
  }
}
