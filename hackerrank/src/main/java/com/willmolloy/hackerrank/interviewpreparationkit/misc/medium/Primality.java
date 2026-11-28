package com.willmolloy.hackerrank.interviewpreparationkit.misc.medium;

import java.util.stream.IntStream;

/**
 * <a
 * href=https://www.hackerrank.com/interview/interview-preparation-kit/miscellaneous/challenges>https://www.hackerrank.com/interview/interview-preparation-kit/miscellaneous/challenges</a>.
 *
 * <p>Runtime: O(sqrt(n))
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface Primality {

  boolean primality(int n);

  /** Java solution. */
  final class Java implements Primality {

    @Override
    public boolean primality(int n) {
      return n > 1
          && (n == 2 || IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(k -> n % k == 0));
    }
  }
}
