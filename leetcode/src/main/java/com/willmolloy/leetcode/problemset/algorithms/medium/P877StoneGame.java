package com.willmolloy.leetcode.problemset.algorithms.medium;

/**
 * <a href=https://leetcode.com/problems/stone-game>https://leetcode.com/problems/stone-game</a>.
 *
 * <p>Runtime: O(1)
 *
 * <p>Space: O(1)
 *
 * <p>Key idea: understand problem constraints
 *
 * @see com.willmolloy.leetcode.problemset.algorithms.hard.P1510StoneGame4
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P877StoneGame {

  // preconditions:
  // piles.length is even
  // piles[i] >= 1
  // sum(piles) is odd

  public boolean stoneGame(int[] piles) {
    // if both play optimally and Alex goes first how can he lose?
    // couldn't come up with a test case against this so submitted and it was accepted
    return true;
  }
}
