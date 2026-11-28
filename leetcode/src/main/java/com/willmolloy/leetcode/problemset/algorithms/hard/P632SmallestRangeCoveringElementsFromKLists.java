package com.willmolloy.leetcode.problemset.algorithms.hard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <a
 * href=https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists>https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists</a>.
 *
 * <p>We define the range [a,b] is smaller than range [c,d] if b-a < d-c or a < c if b-a == d-c.
 *
 * <p>Input:[[4,10,15,24,26], [0,9,12,20], [5,18,22,30]] Output: [20,24] Explanation: List 1: [4,
 * 10, 15, 24,26], 24 is in range [20,24]. List 2: [0, 9, 12, 20], 20 is in range [20,24]. List 3:
 * [5, 18, 22, 30], 22 is in range [20,24].
 *
 * @see P76MinimumWindowSubstring
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P632SmallestRangeCoveringElementsFromKLists {

  /**
   * Brute force: Loop all lists, compare each element in that list with others until valid range
   * found (exclude own list) - valid range if can find element in all other lists greater than or
   * equal to current element (stop at first found) time: O(n^3), space: O(1) - I.e. treat elements
   * as 'left' in range and stop once 'right' is found
   *
   * <p>Can optimise this to O(n^2 log k) and O(k) space by using array of pointers (since stopping
   * at first valid element, can just continue from there for the next current element as the lists
   * are sorted). - Can even use binary apply to find the valid right element.
   *
   * <p>Still too slow!
   *
   * <p>Another idea: Merge the k lists, iterate over and find shortest sub array (range) that
   * contains an element from each list. - Similar to 76: Minimum window substring
   *
   * <p>Accepted.
   *
   * <p>Apparently priority queue is another method (min heap) + pointers.
   */
  public int[] smallestRange(List<List<Integer>> sortedLists) {
    List<Element> mergedList = new ArrayList<>();
    Map<Integer, Integer> listsSeen = new HashMap<>();

    // Step 1: merge lists
    for (int list = 0; list < sortedLists.size(); list++) {
      listsSeen.put(list, 0);
      for (int i : sortedLists.get(list)) {
        mergedList.add(new Element(i, list));
      }
    }
    mergedList.sort(Comparator.comparingInt(a -> a.val));

    // Step 2: find smallest sub array that covers an element from each list
    int bestLeft = mergedList.get(0).val;
    int bestRight = mergedList.get(mergedList.size() - 1).val;
    int listsCovered = 0;
    int leftIndex = 0;
    int rightIndex = 0;
    while (rightIndex < mergedList.size()) {
      int list = mergedList.get(rightIndex).list;
      listsSeen.put(list, listsSeen.get(list) + 1);
      if (listsSeen.get(list) == 1) {
        listsCovered++;
      }
      while (listsCovered == sortedLists.size() && leftIndex <= rightIndex) {
        int testLeft = mergedList.get(leftIndex).val;
        int testRight = mergedList.get(rightIndex).val;
        if (testRight - testLeft < bestRight - bestLeft) {
          bestRight = testRight;
          bestLeft = testLeft;
        }
        int removingList = mergedList.get(leftIndex).list;
        listsSeen.put(removingList, listsSeen.get(removingList) - 1);
        if (listsSeen.get(removingList) == 0) {
          listsCovered--;
        }
        leftIndex++;
      }
      rightIndex++;
    }
    return new int[] {bestLeft, bestRight};
  }

  /** An element and the list it came from. */
  private static final class Element {
    final int val;
    final int list;

    Element(int value, int list) {
      this.val = value;
      this.list = list;
    }
  }
}
