package com.willmolloy.projecteuler.problems.difficulty5;

import com.google.common.base.Preconditions;
import com.google.common.math.LongMath;

/**
 * <a href=https://projecteuler.net/problem=7>https://projecteuler.net/problem=7</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P7NthPrime {

  int apply(int n);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n)
   */
  final class Java implements P7NthPrime {

    @Override
    public int apply(int n) {
      Preconditions.checkArgument(n > 0);
      if (n == 1) {
        return 2;
      }

      int count = 2;
      int prime = 3;
      while (count < n) {
        prime += 2;
        if (LongMath.isPrime(prime)) {
          count++;
        }
      }
      return prime;
    }
  }
}
