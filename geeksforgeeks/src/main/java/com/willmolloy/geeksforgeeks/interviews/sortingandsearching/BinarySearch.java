package com.willmolloy.geeksforgeeks.interviews.sortingandsearching;

import com.willmolloy.geeksforgeeks.Util;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * <a href=http://geeksquiz.com/binary-search/>http://geeksquiz.com/binary-search/</a>.
 *
 * <p>O(log n)
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
@SuppressFBWarnings({
  "NP_DEREFERENCE_OF_READLINE_VALUE",
  "THROWS_METHOD_THROWS_CLAUSE_BASIC_EXCEPTION"
})
final class BinarySearch {

  public static void main(String[] args) throws Exception {
    new BinarySearch().readAndProcess();
  }

  // 10 8 10 25
  // 10 = num items
  // 8 = key location
  // 10 = linear apply time per element
  // 25 = binary apply time per element
  // print 1 for linear
  // print 2 for binary

  // binary =
  // 10 (1..10) -> 5 (6..10) -> 8 = 2 (elements seen) x 25 = 50 time units
  // linear = 8 x 10 = 80 time units
  // binary wins!
  private void readAndProcess() throws Exception {
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    int testCases = Integer.parseInt(reader.readLine());
    for (int i = 0; i < testCases; i++) {
      int[] line = Util.transfer(reader.readLine(), " ");
      int items = line[0];
      int key = line[1];
      int g = line[2];
      int s = line[3];
      int winner = solve(items, key, g, s);
      // CHECKSTYLE IGNORE Regexp FOR NEXT 1 LINES
      System.out.println(winner + "");
    }
    reader.close();
  }

  private int solve(int items, int key, int gautamMultiplier, int subhashMultiplier) {
    int binaryComparisons = binarySearch(items, key);
    int gautamTime = key * gautamMultiplier;
    int subhashTime = binaryComparisons * subhashMultiplier;
    return gautamTime < subhashTime ? 1 : 2;
  }

  private int binarySearch(int items, int key) {
    int low = 1;
    int high = items;
    int count = 0;
    while (low <= high) {
      count++;
      int middle = (low + high) / 2;
      if (middle == key) {
        break;
      } else if (middle < key) {
        low = middle + 1;
      } else {
        high = middle - 1;
      }
    }
    return count;
  }
}
