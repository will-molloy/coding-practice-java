package com.willmolloy.projecteuler.problems.difficulty5;

import java.util.stream.IntStream;

/**
 * <a href=https://projecteuler.net/problem=1>https://projecteuler.net/problem=1</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P1MultiplesOf3And5 {

  Integer solve(int limit);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n)
   */
  final class Java implements P1MultiplesOf3And5 {

    @Override
    public Integer solve(int limit) {
      return IntStream.range(0, limit).filter(i -> i % 3 == 0 || i % 5 == 0).sum();
    }
  }
}
