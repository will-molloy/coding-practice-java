package com.willmolloy.projecteuler.problems.difficulty5

import com.willmolloy.projecteuler.common.Maths.factorial

import java.math.BigInteger

/**
 * Starting in the top left corner of a 2×2 grid, and only being able to move to the right and down,
 * there are exactly 6 routes to the bottom right corner.
 *
 * How many such routes are there through a 20×20 grid?
 */
final class P15LatticePathsScala extends P15LatticePaths {

  override def apply(rows: Int, cols: Int): BigInteger = latticePaths(rows, cols).bigInteger

  // it's just binomial coefficient (i.e. permutations of binary number)
  // e.g. 0 = down, 1 = right
  // 2x2 -> (1100) (1010) (1001) (0110) (0101) (0011)
  private def latticePaths(rows: Int, cols: Int): BigInt =
    BigInt(factorial(rows + cols)) / (BigInt(factorial(rows)) * BigInt(factorial(cols)))
}
