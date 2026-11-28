package com.willmolloy.leetcode.problemset.algorithms.easy;

import java.util.HashSet;
import java.util.Set;

/**
 * <a
 * href=https://leetcode.com/problems/contains-duplicate>https://leetcode.com/problems/contains-duplicate</a>.
 *
 * @see P219ContainsDuplicate2
 * @see com.willmolloy.leetcode.problemset.algorithms.medium.P220ContainsDuplicate3
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P217ContainsDuplicate {

  public boolean containsDuplicate(int[] nums) {
    Set<Integer> set = new HashSet<>();
    for (int i : nums) {
      if (!set.add(i)) {
        return true;
      }
    }
    return false;
  }
}
