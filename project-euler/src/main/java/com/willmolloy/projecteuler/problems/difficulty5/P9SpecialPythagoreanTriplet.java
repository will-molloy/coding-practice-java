package com.willmolloy.projecteuler.problems.difficulty5;

import java.util.Optional;
import org.apache.commons.lang3.tuple.Triple;

/**
 * <a href=https://projecteuler.net/problem=9>https://projecteuler.net/problem=9</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P9SpecialPythagoreanTriplet {

  Optional<Triple<Integer, Integer, Integer>> apply(int perimeter);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n ^ 2)
   */
  final class Java implements P9SpecialPythagoreanTriplet {

    @Override
    public Optional<Triple<Integer, Integer, Integer>> apply(int perimeter) {
      for (int a = 1; a <= perimeter - 2; a++) {
        for (int b = a + 1; b < perimeter - a; b++) {
          int c = perimeter - a - b;
          if (a * a + b * b == c * c) {
            return Optional.of(Triple.of(a, b, c));
          }
        }
      }
      return Optional.empty();
    }
  }
}
