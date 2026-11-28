package com.willmolloy.projecteuler.problems.difficulty5;

import com.willmolloy.projecteuler.common.Maths;
import java.util.Arrays;
import java.util.Locale;

/**
 * <a href=https://projecteuler.net/problem=42>https://projecteuler.net/problem=42</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P42CodedTriangleNumbers {

  long countTriangleWords(String... words);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n)
   */
  final class Java implements P42CodedTriangleNumbers {

    @Override
    public long countTriangleWords(String... words) {
      return Arrays.stream(words).parallel().filter(Java::isTriangleWord).count();
    }

    private static boolean isTriangleWord(String word) {
      int value = word.toUpperCase(Locale.getDefault()).chars().map(c -> c - 'A' + 1).sum();
      return isTriangleNumber(value);
    }

    private static boolean isTriangleNumber(int value) {
      // naive: iterate all n until value matched
      // return IntStream.iterate(1, n -> n + 1)
      // .map(n -> (n * (n + 1) / 2))
      // .takeWhile(triangleNumber -> triangleNumber <= value)
      // .anyMatch(triangleNumber -> triangleNumber == value);

      // better: inverse the formula (use quadratic formula)
      double inverseTriangleValue = (-1 + Math.sqrt(1 + 8 * value)) / 2;
      // valid if it produced a positive integer
      return inverseTriangleValue > 0 && Maths.isInteger(inverseTriangleValue);
    }
  }
}
