package com.willmolloy.geeksforgeeks.interviews.sortingandsearching;

/**
 * <a
 * href=https://www.geeksforgeeks.org/given-sorted-array-number-x-find-pair-array-whose-sum-closest-x/>https://www.geeksforgeeks.org/given-sorted-array-number-x-find-pair-array-whose-sum-closest-x/</a>.
 *
 * <p>O(n^2) comparing all pairs O(n) using l/r pointers (since array is sorted) O(n) using map?
 * e.g. if unsorted array -> would boggle down to n^2 since still have to compare all elements for
 * given element Better off sorting and running over (O(n log n) for unsorted a)
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class ClosestPairSumSortedArray {

  // Assume a is sorted
  int[] closest(int[] a, int target) {
    int l = 0;
    int r = a.length - 1;
    int bestDifference = Integer.MAX_VALUE;

    int resultL = 0;
    int resultR = a.length - 1;

    while (r > l) {
      int currentSum = a[l] + a[r];
      int currentDifference = Math.abs(currentSum - target);
      if (currentDifference < bestDifference) {
        bestDifference = currentDifference;
        resultL = l;
        resultR = r;
      }

      if (currentSum < target) {
        l++;
      } else {
        r--;
      }
    }
    return new int[] {a[resultL], a[resultR]};
  }
}
