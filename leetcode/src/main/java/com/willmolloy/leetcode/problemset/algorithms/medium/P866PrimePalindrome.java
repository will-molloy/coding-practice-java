package com.willmolloy.leetcode.problemset.algorithms.medium;

/**
 * <a
 * href=https://leetcode.com/problems/prime-palindrome>https://leetcode.com/problems/prime-palindrome</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P866PrimePalindrome {

  /**
   * Proven: All even sized palindromes are multiples of 11. <a
   * href=https://leetcode.com/problems/prime-palindrome/discuss/146798/Search-Palindrome-with-Even-Digits>https://leetcode.com/problems/prime-palindrome/discuss/146798/Search-Palindrome-with-Even-Digits</a>
   *
   * <p>Therefore we only apply odd sized palindromes beyond 11.
   */
  public int primePalindrome(int n) {
    if (n == 1 || n == 2) {
      return 2;
    }
    if (n >= 8 && n <= 11) {
      return 11;
    }
    n = nextOdd(n);
    int runningDivisor = 1;
    while (true) {
      while (n / runningDivisor >= 10) {
        runningDivisor *= 10;
      }
      if (digitLength(n) % 2 == 0) {
        runningDivisor *= 10;
        n = runningDivisor + 1;
      }
      if (isPrimePalindrome(n, runningDivisor)) {
        return n;
      } else {
        n += 2;
      }
    }
  }

  private int nextOdd(int n) {
    return n % 2 == 0 ? n + 1 : n;
  }

  private int digitLength(int n) {
    return (int) Math.ceil(Math.log10(n));
  }

  private boolean isPrimePalindrome(int n, int runningDivisor) {
    return isPalindrome(n, runningDivisor) && isPrime(n);
  }

  private boolean isPalindrome(int n, int runningDivisor) {
    while (runningDivisor > 1) {
      int head = n / runningDivisor;
      int back = n % 10;
      if (head != back) {
        return false;
      }
      n = (n % runningDivisor) / 10;
      runningDivisor /= 100;
    }
    return true;
  }

  private boolean isPrime(int n) {
    if (n < 2 || n % 2 == 0) {
      return n == 2;
    }
    for (int i = 3; i <= Math.sqrt(n); i += 2) {
      if (n % i == 0) {
        return false;
      }
    }
    return true;
  }
}
