package com.willmolloy.geeksforgeeks.interviews.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/**
 * <a
 * href=https://www.geeksforgeeks.org/boggle-find-possible-words-board-characters/>https://www.geeksforgeeks.org/boggle-find-possible-words-board-characters/</a>.
 *
 * <p><a
 * href=https://practice.geeksforgeeks.org/problems/word-boggle/0>https://practice.geeksforgeeks.org/problems/word-boggle/0</a>
 *
 * <p>Optimisation: - Store built words + ending positions - Then those which begin with these
 * solved words can be reduced (i.e. run dfs on the suffix)
 *
 * <p>O(words * (chars)) Edges proportional to chars, maybe chars ^ 2?
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class WordBoggleDfs {

  /** Return buildable words in sorted order. */
  String[] buildableWords(String[][] chars, String[] words) { // Graph of characters + word list
    List<String> result = new ArrayList<>();

    for (String w :
        new HashSet<>(Arrays.asList(words))) { // No point processing a word multiple times
      if (canBuild(w, chars)) {
        result.add(w);
      }
    }
    Collections.sort(result); // Requirement
    return result.toArray(new String[] {});
  }

  private boolean canBuild(String word, String[][] graph) {
    if (word.length() < 1) {
      return true;
    }
    String wordHead = word.substring(0, 1);
    // Find starting position(s)
    for (int i = 0; i < graph.length; i++) {
      for (int j = 0; j < graph[0].length; j++) {
        if (wordHead.equals(graph[i][j])) {
          // Can now only venture in adjacent positions (8 of them) and use unique characters
          boolean dfs =
              dfs(word.substring(1), i, j, graph, new boolean[graph.length][graph[0].length]);
          if (dfs) {
            return true;
          }
        }
      }
    }
    return false;
  }

  private boolean dfs(String word, int i, int j, String[][] chars, boolean[][] seen) {
    seen[i][j] = true;
    if (0 == word.length()) {
      return true;
    }
    int n = chars.length;
    int m = chars[0].length;
    String wordHead = word.substring(0, 1);
    String wordTail = word.substring(1);

    // Left
    if (i > 0 && !seen[i - 1][j] && chars[i - 1][j].equals(wordHead)) {
      boolean dfs = dfs(wordTail, i - 1, j, chars, seen);
      if (dfs) {
        return true;
      }
    }

    // Right
    if (i + 1 < n && !seen[i + 1][j] && chars[i + 1][j].equals(wordHead)) {
      boolean dfs = dfs(wordTail, i + 1, j, chars, seen);
      if (dfs) {
        return true;
      }
    }

    // Up
    if (j > 0 && !seen[i][j - 1] && chars[i][j - 1].equals(wordHead)) {
      boolean dfs = dfs(wordTail, i, j - 1, chars, seen);
      if (dfs) {
        return true;
      }
    }

    // Down
    if (j + 1 < m && !seen[i][j + 1] && chars[i][j + 1].equals(wordHead)) {
      boolean dfs = dfs(wordTail, i, j + 1, chars, seen);
      if (dfs) {
        return true;
      }
    }

    // Up Left
    if (j > 0 && i > 0 && !seen[i - 1][j - 1] && chars[i - 1][j - 1].equals(wordHead)) {
      boolean dfs = dfs(wordTail, i - 1, j - 1, chars, seen);
      if (dfs) {
        return true;
      }
    }

    // Up Right
    if (j > 0 && i + 1 < n && !seen[i + 1][j - 1] && chars[i + 1][j - 1].equals(wordHead)) {
      boolean dfs = dfs(wordTail, i + 1, j - 1, chars, seen);
      if (dfs) {
        return true;
      }
    }

    // Down Left
    if (j + 1 < m && i > 0 && !seen[i - 1][j + 1] && chars[i - 1][j + 1].equals(wordHead)) {
      boolean dfs = dfs(wordTail, i - 1, j + 1, chars, seen);
      if (dfs) {
        return true;
      }
    }

    // Down Right
    if (j + 1 < m && i + 1 < n && !seen[i + 1][j + 1] && chars[i + 1][j + 1].equals(wordHead)) {
      boolean dfs = dfs(wordTail, i + 1, j + 1, chars, seen);
      if (dfs) {
        return true;
      }
    }
    return false;
  }
}
