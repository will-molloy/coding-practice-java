package com.willmolloy.hackerrank.interviewpreparationkit.arrays.easy;

/**
 * <a
 * href=https://www.hackerrank.com/challenges/ctci-array-left-rotation/problem?h_l=interview&playlist_slugs%5B%5D%5B%5D=interview-preparation-kit&playlist_slugs%5B%5D%5B%5D=arrays>problem
 * link</a>.
 *
 * <p>Rotate the array towards the left d times.
 *
 * <p>Runtime: O(n)
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface LeftRotation {

  int[] rotLeft(int[] a, int d);

  /** Java solution. */
  final class Java implements LeftRotation {

    @Override
    public int[] rotLeft(int[] a, int d) {
      int[] copy = new int[a.length];
      for (int i = 0; i < a.length; i++) {
        copy[i] = a[(i + d) % a.length];
      }
      return copy;
    }
  }
}
