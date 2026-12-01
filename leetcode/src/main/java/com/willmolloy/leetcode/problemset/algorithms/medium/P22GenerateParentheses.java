package com.willmolloy.leetcode.problemset.algorithms.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * <a
 * href=https://leetcode.com/problems/generate-parentheses>https://leetcode.com/problems/generate-parentheses</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P22GenerateParentheses {

  List<String> generateParenthesis(int n);

  /**
   * Java solution.
   *
   * <p>Runtime: TODO O() ?? some x^n
   */
  final class Java implements P22GenerateParentheses {

    @Override
    public List<String> generateParenthesis(int n) {
      if (n < 0) {
        throw new IllegalArgumentException("n must be non-negative");
      }
      return generateParenthesis(new ArrayList<>(), "", 0, 0, n);
    }

    private List<String> generateParenthesis(
        List<String> results, String temp, int open, int closed, int n) {
      if (temp.length() == n * 2) {
        results.add(temp);
      }
      // add open parenthesis first in DFS manner until limit (size/2) is reached
      if (open < n) {
        generateParenthesis(results, temp + "(", open + 1, closed, n);
      }
      // only add closed parenthesis after enough open parenthesis are added
      if (closed < open) {
        generateParenthesis(results, temp + ")", open, closed + 1, n);
      }
      return results;
    }
  }
}
