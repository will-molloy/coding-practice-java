package com.willmolloy.leetcode.problemset.algorithms.easy;

import java.util.HashSet;
import java.util.Set;

/**
 * <a
 * href=https://leetcode.com/problems/contains-duplicate-ii>https://leetcode.com/problems/contains-duplicate-ii</a>.
 *
 * @see P217ContainsDuplicate
 * @see com.willmolloy.leetcode.problemset.algorithms.medium.P220ContainsDuplicate3
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P219ContainsDuplicate2 {

  public boolean containsNearbyDuplicate(int[] nums, int k) {
    Set<Integer> set = new HashSet<>();
    for (int i = 0; i < nums.length; i++) {
      if (!set.add(nums[i])) {
        return true;
      }
      if (i >= k) {
        set.remove(nums[i - k]);
      }
    }
    return false;
  }
}
