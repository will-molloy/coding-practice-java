package com.willmolloy.leetcode.problemset.algorithms.hard;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P30SubstringWithConcatenationOfAllWordsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P30SubstringWithConcatenationOfAllWordsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P30SubstringWithConcatenationOfAllWords.Java()),
        Arguments.of(new P30SubstringWithConcatenationOfAllWordsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(P30SubstringWithConcatenationOfAllWords solution) {
    assertThat(solution.findSubstring("barfoothefoobarman", new String[] {"foo", "bar"}))
        .containsExactly(0, 9);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(P30SubstringWithConcatenationOfAllWords solution) {
    assertThat(
            solution.findSubstring(
                "wordgoodgoodgoodbestword", new String[] {"word", "good", "best", "word"}))
        .isEmpty();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void noWords(P30SubstringWithConcatenationOfAllWords solution) {
    assertThat(solution.findSubstring("nothing", new String[0])).isEmpty();
    assertThat(solution.findSubstring("", new String[0])).isEmpty();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void emptyString(P30SubstringWithConcatenationOfAllWords solution) {
    assertThat(solution.findSubstring("", new String[] {"hello"})).isEmpty();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void wordsNotSpreadEvenly(P30SubstringWithConcatenationOfAllWords solution) {
    assertThat(
            solution.findSubstring(
                "lingmindraboofooowingdingbarrwingmonkeypoundcake",
                new String[] {"fooo", "barr", "wing", "ding", "wing"}))
        .containsExactly(13);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void fitsOnceIntoEndOfString(P30SubstringWithConcatenationOfAllWords solution) {
    assertThat(
            solution.findSubstring(
                "wordgoodgoodgoodbestword", new String[] {"word", "good", "best", "good"}))
        .containsExactly(8);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void fitsExactlyIntoString(P30SubstringWithConcatenationOfAllWords solution) {
    assertThat(
            solution.findSubstring(
                "goodgoodbestword", new String[] {"word", "good", "best", "good"}))
        .containsExactly(0);
  }
}
