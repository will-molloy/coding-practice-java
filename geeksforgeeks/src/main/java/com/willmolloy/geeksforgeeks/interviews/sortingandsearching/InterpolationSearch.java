package com.willmolloy.geeksforgeeks.interviews.sortingandsearching;

/**
 * <a
 * href=https://www.geeksforgeeks.org/interpolation-search/>https://www.geeksforgeeks.org/interpolation-search/</a>.
 *
 * <p>Useful for arrays that have uniformly distributed values. E.g. [10, 12, 13, 16, 18, 19, 20,
 * 21, 22, 23, 24, 33, 35, 42, 47] ??? Like a weighted Binary search
 *
 * <p>O(log n)
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class InterpolationSearch {

  int interpolationSearch(int[] arr, int x) {
    int lo = 0;
    int hi = (arr.length - 1);

    while (lo <= hi && x >= arr[lo] && x <= arr[hi]) {

      // Probing the position with keeping
      // uniform distribution in mind.
      int pos = lo + (((hi - lo) / (arr[hi] - arr[lo])) * (x - arr[lo]));

      if (arr[pos] == x) {
        return pos;
      }

      // If x is larger, x is in upper part
      if (arr[pos] < x) {
        lo = pos + 1;
      } else {
        // If x is smaller, x is in the lower part
        hi = pos - 1;
      }
    }
    return -1;
  }
}
