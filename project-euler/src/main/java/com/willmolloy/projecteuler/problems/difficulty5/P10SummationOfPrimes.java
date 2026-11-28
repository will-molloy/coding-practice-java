package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.base.Preconditions.checkArgument;

import com.willmolloy.projecteuler.common.Maths;

/**
 * <a href=https://projecteuler.net/problem=10>https://projecteuler.net/problem=10</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P10SummationOfPrimes {

  long apply(int below);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n log(log(n)))
   */
  final class Java implements P10SummationOfPrimes {

    @Override
    public long apply(int below) {
      checkArgument(below > 2);

      return Maths.allPrimesBelow(below).stream().mapToLong(i -> i).reduce(0L, Long::sum);
    }
  }
}
