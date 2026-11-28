package com.willmolloy.leetcode.problemset.algorithms.hard;

/**
 * <a
 * href=https://leetcode.com/problems/regular-expression-matching>https://leetcode.com/problems/regular-expression-matching</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P10RegularExpressionMatching {

  boolean isMatch(String s, String p);

  /**
   * Java solution.
   *
   * <p>Runtime: TODO O()
   */
  final class Java implements P10RegularExpressionMatching {

    @Override
    public boolean isMatch(String s, String p) {
      return s != null && p != null && s.matches(p);
    }
  }
}
