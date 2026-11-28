package com.willmolloy.geeksforgeeks.interviews.graph;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * WordBoggleDfsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class WordBoggleDfsTest {

  @Test
  void twoOfFourBuildableWords() {
    assertThat(
            new WordBoggleDfs()
                .buildableWords(
                    new String[][] {{"G", "I", "Z"}, {"U", "E", "K"}, {"Q", "S", "E"}},
                    new String[] {"GEEKS", "FOR", "QUIZ", "GO"}))
        .isEqualTo(new String[] {"GEEKS", "QUIZ"});
  }

  @Test
  void twoOfTwoBuildableWords() {
    assertThat(
            new WordBoggleDfs()
                .buildableWords(
                    new String[][] {{"d", "d"}, {"b", "f"}, {"e", "c"}, {"b", "c"}, {"d", "c"}},
                    new String[] {"db", "bcd"}))
        .isEqualTo(new String[] {"bcd", "db"});
  }
}
