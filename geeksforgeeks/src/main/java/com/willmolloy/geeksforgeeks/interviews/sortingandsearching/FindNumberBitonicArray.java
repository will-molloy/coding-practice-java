package com.willmolloy.geeksforgeeks.interviews.sortingandsearching;

import static com.willmolloy.geeksforgeeks.Util.transfer;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * <a
 * href=https://www.geeksforgeeks.org/search-an-element-in-a-sorted-and-pivoted-array/>https://www.geeksforgeeks.org/search-an-element-in-a-sorted-and-pivoted-array/</a>.
 *
 * <p>Bitonic array: increasing elements followed by decreasing elements e.g. [1 2 7 4 3]
 *
 * <p>Binary apply can work but still results in O(n) anyway therefore used linear apply.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
@SuppressFBWarnings({
  "NP_DEREFERENCE_OF_READLINE_VALUE",
  "THROWS_METHOD_THROWS_CLAUSE_BASIC_EXCEPTION"
})
final class FindNumberBitonicArray {

  public static void main(String[] args) throws Exception {
    new FindNumberBitonicArray().readAndProcess();
  }

  private void readAndProcess() throws Exception {
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    int numTests = Integer.parseInt(reader.readLine());

    for (int i = 0; i < numTests; i++) {
      int[] cases = transfer(reader.readLine(), " ");
      int[] array = transfer(reader.readLine(), " ");
      String result = search(array, cases[1]);
      // CHECKSTYLE IGNORE Regexp FOR NEXT 1 LINES
      System.out.println(result);
    }
    reader.close();
  }

  private String search(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
      if (array[i] == target) {
        return i + "";
      }
    }
    return "OOPS! NOT FOUND";
  }
}
