package com.willmolloy.leetcode.problemset.algorithms.hard

/**
 * Created by Will on 10/02/2019
 *
 * Description:
 *
 * Runtime: O(n)
 *
 * External links: https://leetcode.com/problems/regular-expression-matching/
 */
final class P10RegularExpressionMatchingScala extends P10RegularExpressionMatching {

  // DP solution https://leetcode.com/problems/regular-expression-matching/discuss/5651/Easy-DP-Java-Solution-with-detailed-Explanation
  // Recursion solution https://leetcode.com/problems/regular-expression-matching/discuss/232005/recursive-with-memoization

  // DP solution:
  // Build up from s x p, checking each substring of s is valid for each substring of p
  // Return complete s matches complete p (i.e. where both are completely exhausted)
  override def isMatch(s: String, p: String): Boolean = {
    require(s != null && p != null)
    val dp = Array.fill(s.length + 1)(Array.fill(p.length + 1)(false))
    dp(0)(0) = true

    for (j <- p.indices) {
      if (p(j) == '*' && dp(0)(j - 1)) // use zero times
        {
          dp(0)(j + 1) = true
        }
    }

    for (i <- s.indices) {
      for (j <- p.indices) {
        if (p(j) == '.' || p(j) == s(i)) // valid char found
          {
            dp(i + 1)(j + 1) = dp(i)(j)
          }
        if (p(j) == '*') // check '*' use is valid
          {
            if (p(j - 1) != s(i) && p(j - 1) != '.') {
              dp(i + 1)(j + 1) = dp(i + 1)(j - 1) // Use prev char zero times
            } else {
              // Use prev char multiple, zero, or one time
              dp(i + 1)(j + 1) = dp(i + 1)(j) || dp(i)(j + 1) || dp(i + 1)(j - 1)
            }
          }
      }
    }
    dp(s.length)(p.length)
  }
}
