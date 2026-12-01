package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P14LongestCommonPrefixTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P14LongestCommonPrefixTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P14LongestCommonPrefix.Java()),
        Arguments.of(new P14LongestCommonPrefixScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(P14LongestCommonPrefix function) {
    assertThat(function.longestCommonPrefix(new String[] {"flower", "flow", "flight"}))
        .isEqualTo("fl");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(P14LongestCommonPrefix function) {
    assertThat(function.longestCommonPrefix(new String[] {"dog", "racecar", "car"})).isEmpty();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void singleString(P14LongestCommonPrefix function) {
    assertThat(function.longestCommonPrefix(new String[] {"hithere"})).isEqualTo("hithere");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void multipleEqualStrings(P14LongestCommonPrefix function) {
    assertThat(function.longestCommonPrefix(new String[] {"abc", "abc", "abc"})).isEqualTo("abc");
    assertThat(function.longestCommonPrefix(new String[] {"repeat", "repeat", "repeat"}))
        .isEqualTo("repeat");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void stringsGetLonger(P14LongestCommonPrefix function) {
    assertThat(function.longestCommonPrefix(new String[] {"a", "ab", "abc"})).isEqualTo("a");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void stringsGetShorter(P14LongestCommonPrefix function) {
    assertThat(function.longestCommonPrefix(new String[] {"abc", "ab", "a"})).isEqualTo("a");
    assertThat(function.longestCommonPrefix(new String[] {"aa", "a"})).isEqualTo("a");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void nullAndEmpty(P14LongestCommonPrefix function) {
    assertThat(function.longestCommonPrefix(null)).isEmpty();
    assertThat(function.longestCommonPrefix(new String[0])).isEmpty();
  }
}
