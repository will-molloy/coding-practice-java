package com.willmolloy.geeksforgeeks;

/**
 * Console input helpers.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
public final class Util {

  private Util() {}

  /** Parses a line of integers split by {@code regex}. */
  public static int[] transfer(String line, String regex) {
    String[] tokens = line.split(regex);
    int size = tokens.length;
    int[] array = new int[size];
    for (int i = 0; i < size; i++) {
      array[i] = Integer.parseInt(tokens[i]);
    }
    return array;
  }

  /** Prints an array on one line. */
  public static void printArray(int[] array) {
    for (int i : array) {
      // CHECKSTYLE IGNORE Regexp FOR NEXT 1 LINES
      System.out.print(i + " ");
    }
    // CHECKSTYLE IGNORE Regexp FOR NEXT 1 LINES
    System.out.println();
  }

  /** Swaps two array elements. */
  public static void swap(int[] array, int index1, int index2) {
    int temp = array[index1];
    array[index1] = array[index2];
    array[index2] = temp;
  }
}
