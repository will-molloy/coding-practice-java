package com.willmolloy.geeksforgeeks.interviews.arraysandstrings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <a
 * href=https://www.geeksforgeeks.org/sum-of-two-linked-lists/>https://www.geeksforgeeks.org/sum-of-two-linked-lists/</a>.
 *
 * <p>O(n + m (reverse) + max(n,m) (sum) + n + m (reverse again)) -> O(n + m) O(n + m) extra space
 *
 * <p>Yeah did this with leetcode so used arrays here
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class SumTwoNumbersRepresentedAsArrays {

  Integer[] sum(int[] a1, int[] a2) {
    // Want to reverse the arrays -> Or use recursion ..
    a1 = reverse(a1);
    a2 = reverse(a2);

    // Sum!
    List<Integer> sum = new ArrayList<>();
    int carry = 0;
    for (int i = 0, j = 0; carry != 0 || i < a1.length || j < a2.length; i++, j++) {
      int temp = carry;
      if (i < a1.length) {
        temp += a1[i];
      }
      if (j < a2.length) {
        temp += a2[j];
      }
      int res = temp % 10;
      carry = temp / 10;
      sum.add(res);
    }

    // Reverse to correct order
    Collections.reverse(sum);
    return sum.toArray(new Integer[] {});
  }

  private int[] reverse(int[] a) {
    int[] res = new int[a.length];
    for (int i = a.length - 1; i >= 0; i--) {
      res[a.length - 1 - i] = a[i];
    }
    return res;
  }
}
