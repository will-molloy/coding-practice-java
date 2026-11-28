package com.willmolloy.projecteuler.problems.difficulty5;

import com.google.common.base.Preconditions;
import java.util.stream.IntStream;

/**
 * <a href=https://projecteuler.net/problem=6>https://projecteuler.net/problem=6</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P6SumSquareDifference {

  int apply(int n);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n)
   */
  final class Java implements P6SumSquareDifference {

    @Override
    public int apply(int n) {
      Preconditions.checkArgument(n > 1);

      int sumOfSquares = IntStream.rangeClosed(1, n).map(i -> i * i).sum();
      int sum = (n + 1) * n / 2;
      int squareOfSum = sum * sum;
      return squareOfSum - sumOfSquares;
    }
  }
}
