package com.willmolloy.projecteuler.problems.difficulty5;

import static com.willmolloy.projecteuler.common.Strings.isPalindrome;

import java.util.stream.IntStream;

/**
 * <a href=https://projecteuler.net/problem=36>https://projecteuler.net/problem=36</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P36DoubleBasePalindromes {

  int doubleBasePalindromeSum(int limit);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n)
   */
  final class Java implements P36DoubleBasePalindromes {

    @Override
    public int doubleBasePalindromeSum(int limit) {
      return IntStream.range(1, limit).parallel().filter(Java::isDoubleBasePalindrome).sum();
    }

    private static boolean isDoubleBasePalindrome(int n) {
      return isPalindrome(String.valueOf(n)) && isPalindrome(Integer.toBinaryString(n));
    }
  }
}
