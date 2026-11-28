package com.willmolloy.projecteuler.problems.difficulty5;

import java.math.BigInteger;
import java.util.List;

/**
 * <a href=https://projecteuler.net/problem=13>https://projecteuler.net/problem=13</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P13LargeSum {

  String apply(List<BigInteger> numbers, int numDigits);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n * m) (addition is linear?)
   */
  final class Java implements P13LargeSum {

    @Override
    public String apply(List<BigInteger> numbers, int numDigits) {
      return numbers.stream()
          .reduce(BigInteger.valueOf(0), BigInteger::add)
          .toString()
          .substring(0, numDigits);
    }
  }
}
