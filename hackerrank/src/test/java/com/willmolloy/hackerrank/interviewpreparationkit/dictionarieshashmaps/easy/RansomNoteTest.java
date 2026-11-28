package com.willmolloy.hackerrank.interviewpreparationkit.dictionarieshashmaps.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * RansomNoteTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class RansomNoteTest {

  static Stream<Arguments> solutions() {
    return Stream.of(Arguments.of(new RansomNote.Java()), Arguments.of(new RansomNoteScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void canConstructNote(RansomNote solution) {
    assertThat(
            solution.checkMagazine(
                new String[] {"give", "me", "one", "grand", "today"},
                new String[] {"give", "one", "grand", "today"}))
        .isTrue();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void cannotConstructNote(RansomNote solution) {
    assertThat(
            solution.checkMagazine(
                new String[] {"give", "me", "one", "grand", "tonight"},
                new String[] {"give", "one", "grand", "today"}))
        .isFalse();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void canConstructNoteWithUnusedWords(RansomNote solution) {
    assertThat(
            solution.checkMagazine(
                new String[] {"give", "me", "one", "grand", "today", "night"},
                new String[] {"give", "one", "grand", "today"}))
        .isTrue();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void cannotConstructNoteMissingWordCounts(RansomNote solution) {
    assertThat(
            solution.checkMagazine(
                new String[] {
                  "o", "l", "x", "imjaw", "bee", "khmla", "v", "o", "v", "o", "imjaw", "l", "khmla",
                  "imjaw", " x"
                },
                new String[] {
                  "imjaw", "l", "khmla", "x", "imjaw", "o", "l", "l", "o", "khmla", "v", "bee", "o"
                }))
        .isFalse();
  }
}
