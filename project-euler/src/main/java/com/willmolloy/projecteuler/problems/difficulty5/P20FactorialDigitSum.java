package com.willmolloy.projecteuler.problems.difficulty5;

import com.willmolloy.projecteuler.common.Maths;

/**
 * <a href=https://projecteuler.net/problem=20>https://projecteuler.net/problem=20</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P20FactorialDigitSum {

  int apply(int n);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n) (product and sum..)
   */
  final class Java implements P20FactorialDigitSum {

    @Override
    public int apply(int n) {
      return Maths.factorial(n).toString().chars().map(Character::getNumericValue).sum();
    }
  }
}
