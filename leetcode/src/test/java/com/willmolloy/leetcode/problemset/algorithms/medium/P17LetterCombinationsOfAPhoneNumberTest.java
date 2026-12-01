package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P17LetterCombinationsOfAPhoneNumberTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P17LetterCombinationsOfAPhoneNumberTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P17LetterCombinationsOfAPhoneNumber.Java()),
        Arguments.of(new P17LetterCombinationsOfAPhoneNumberScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example(P17LetterCombinationsOfAPhoneNumber function) {
    assertThat(function.letterCombinations("23"))
        .containsExactly("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void threeDigits(P17LetterCombinationsOfAPhoneNumber function) {
    assertThat(function.letterCombinations("234"))
        .containsExactly(
            "adg", "adh", "adi", "aeg", "aeh", "aei", "afg", "afh", "afi", "bdg", "bdh", "bdi",
            "beg", "beh", "bei", "bfg", "bfh", "bfi", "cdg", "cdh", "cdi", "ceg", "ceh", "cei",
            "cfg", "cfh", "cfi");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void withDigitWithFourLetters(P17LetterCombinationsOfAPhoneNumber function) {
    assertThat(function.letterCombinations("27"))
        .containsExactly("ap", "aq", "ar", "as", "bp", "bq", "br", "bs", "cp", "cq", "cr", "cs");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void nullOrEmpty(P17LetterCombinationsOfAPhoneNumber function) {
    assertThat(function.letterCombinations(null)).isEmpty();
    assertThat(function.letterCombinations("")).isEmpty();
  }
}
