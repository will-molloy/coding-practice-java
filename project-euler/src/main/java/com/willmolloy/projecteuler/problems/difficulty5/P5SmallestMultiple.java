package com.willmolloy.projecteuler.problems.difficulty5;

import com.google.common.base.Preconditions;
import java.util.OptionalInt;
import java.util.stream.IntStream;

/**
 * <a href=https://projecteuler.net/problem=5>https://projecteuler.net/problem=5</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P5SmallestMultiple {

  OptionalInt apply(int from, int to);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n ^ 2)
   */
  final class Java implements P5SmallestMultiple {

    @Override
    public OptionalInt apply(int from, int to) {
      Preconditions.checkArgument(to > from);

      return IntStream.iterate(to, i -> i + 1)
          .filter(i -> IntStream.rangeClosed(from, to).allMatch(j -> i % j == 0))
          .findFirst();
    }
  }
}
