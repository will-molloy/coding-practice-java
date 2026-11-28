package com.willmolloy.geeksforgeeks.interviews.dynamicprogramming;

/**
 * <a
 * href=https://www.geeksforgeeks.org/longest-common-subsequence-dp-4/>https://www.geeksforgeeks.org/longest-common-subsequence-dp-4/</a>.
 *
 * <p>Classic dp.
 *
 * <p>recursion -> O(2^min(n,m)) dp -> O(nm)
 *
 * <p>transformation: statements are the same just build bottom up!
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class LongestCommonSubSequence {

  int lcssTopDown(String a, String b) {
    return lcssTopDown(a.toCharArray(), b.toCharArray(), a.length(), b.length());
  }

  private int lcssTopDown(char[] a, char[] b, int aLen, int bLen) {
    if (aLen == 0 || bLen == 0) {
      return 0;
    }
    if (a[aLen - 1] == b[bLen - 1]) {
      return 1 + lcssTopDown(a, b, aLen - 1, bLen - 1);
    }
    return Math.max(lcssTopDown(a, b, aLen - 1, bLen), lcssTopDown(a, b, aLen, bLen - 1));
  }

  int lcssBottomUp(String a, String b) {
    return lcssBottomUp(a.toCharArray(), b.toCharArray(), a.length(), b.length());
  }

  private int lcssBottomUp(char[] a, char[] b, int aLen, int bLen) {
    int[][] lcss = new int[aLen + 1][bLen + 1];
    // base case, both < 0 (use 0 index) so loop from 1

    for (int i = 1; i <= aLen; i++) {
      for (int j = 1; j <= bLen; j++) {
        if (a[i - 1] == b[j - 1]) {
          lcss[i][j] = 1 + lcss[i - 1][j - 1];
        } else {
          lcss[i][j] = Math.max(lcss[i - 1][j], lcss[i][j - 1]);
        }
      }
    }
    return lcss[aLen][bLen];
  }
}
