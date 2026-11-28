package com.willmolloy.projecteuler.problems.difficulty5;

import java.util.Comparator;
import java.util.stream.IntStream;

/**
 * <a href=https://projecteuler.net/problem=39>https://projecteuler.net/problem=39</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P39IntegerRightTriangles {

  int perimeterWithMaxNumberOfSolutions(int limit);

  int numberOfSolutions(int perimeter);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n ^ 3)
   */
  final class Java implements P39IntegerRightTriangles {

    @Override
    public int perimeterWithMaxNumberOfSolutions(int limit) {
      return IntStream.rangeClosed(3, limit)
          .parallel()
          .boxed()
          // max by
          .max(Comparator.comparingInt(this::numberOfSolutions))
          .orElseThrow();
    }

    @Override
    public int numberOfSolutions(int perimeter) {
      return (int)
          IntStream.rangeClosed(1, perimeter - 2)
              .mapToLong(a ->
                  IntStream.range(a + 1, perimeter - a)
                      .filter(b -> {
                        int c = perimeter - a - b;
                        return a * a + b * b == c * c;
                      })
                      .count())
              .sum();
    }
  }
}
