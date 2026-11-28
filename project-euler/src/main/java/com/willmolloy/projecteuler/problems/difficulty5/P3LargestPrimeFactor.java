package com.willmolloy.projecteuler.problems.difficulty5;

import com.google.common.base.Preconditions;
import com.google.common.math.LongMath;
import java.util.stream.LongStream;

/**
 * <a href=https://projecteuler.net/problem=3>https://projecteuler.net/problem=3</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P3LargestPrimeFactor {

  long apply(long n);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n)
   */
  final class Java implements P3LargestPrimeFactor {

    @Override
    public long apply(long n) {
      Preconditions.checkArgument(n > 0);

      return LongStream.iterate((long) Math.sqrt(n), i -> i - 1)
          .filter(p -> n % p == 0 && LongMath.isPrime(p))
          .findFirst()
          .orElse(2);
    }
  }
}
