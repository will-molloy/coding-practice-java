package com.willmolloy.projecteuler.problems.difficulty5;

import com.google.common.math.IntMath;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * <a href=https://projecteuler.net/problem=35>https://projecteuler.net/problem=35</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P35CircularPrimes {

  long numCircularPrimesBelow(int limit);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n)
   */
  final class Java implements P35CircularPrimes {

    @Override
    public long numCircularPrimesBelow(int limit) {
      return IntStream.range(2, limit).parallel().filter(Java::isCircularPrime).count();
    }

    private static boolean isCircularPrime(int n) {
      // test n itself is prime
      if (!IntMath.isPrime(n)) {
        return false;
      }

      // test the rotations of n are prime
      // num rotations is num digits in n
      int[] digits = String.valueOf(n).chars().map(Character::getNumericValue).toArray();
      return IntStream.range(1, digits.length)
          .allMatch(rotateBy -> {
            // rotate left
            int[] rotatedDigits = new int[digits.length];
            for (int j = 0; j < digits.length; j++) {
              rotatedDigits[j] = digits[(j + rotateBy) % digits.length];
            }
            // 'glue' together and test primality
            int rotation =
                Integer.parseInt(
                    Arrays.stream(rotatedDigits)
                        .mapToObj(String::valueOf)
                        .collect(Collectors.joining()));
            return IntMath.isPrime(rotation);
          });
    }
  }
}
