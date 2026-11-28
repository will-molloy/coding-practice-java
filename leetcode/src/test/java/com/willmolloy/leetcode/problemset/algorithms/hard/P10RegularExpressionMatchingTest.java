package com.willmolloy.leetcode.problemset.algorithms.hard;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P10RegularExpressionMatchingTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P10RegularExpressionMatchingTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P10RegularExpressionMatching.Java()),
        Arguments.of(new P10RegularExpressionMatchingScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("a", "aa")).isFalse();
    assertThat(function.isMatch("aa", "a")).isFalse();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("aa", "a*")).isTrue();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example3(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("ab", ".*")).isTrue();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example4(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("aab", "c*a*b")).isTrue();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example5(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("mississippi", "mis*is*p*.")).isFalse();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void duplicatesWithoutStar(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("aa", "aa")).isTrue();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void emptyPattern(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("a", "")).isFalse();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void emptyString(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("", "abc")).isFalse();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void dotsWithoutStars(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("abc", "...")).isTrue();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void smallerPattern(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("abcd", "d*")).isFalse();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void stringExhaustedButPatternLeft(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("ab", ".*c")).isFalse();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void dotsInMiddle(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("aaa", "a.a")).isTrue();
    assertThat(function.isMatch("aaba", "a..a")).isTrue();
    assertThat(function.isMatch("aabafgbzc", "a..a..b.c")).isTrue();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void starsInMiddle(P10RegularExpressionMatching function) {
    assertThat(function.isMatch("aaa", "a*a")).isTrue();
    assertThat(function.isMatch("aaaa", "ab*a*c*a")).isTrue();
    assertThat(function.isMatch("abc", "a.*c")).isTrue();
  }
}
