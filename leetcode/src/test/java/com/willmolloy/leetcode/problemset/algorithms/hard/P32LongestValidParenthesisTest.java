package com.willmolloy.leetcode.problemset.algorithms.hard;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P32LongestValidParenthesisTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P32LongestValidParenthesisTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P32LongestValidParenthesis.Java()),
        Arguments.of(new P32LongestValidParenthesisScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(P32LongestValidParenthesis fun) {
    assertThat(fun.longestValidParentheses("(()")).isEqualTo(2);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(P32LongestValidParenthesis fun) {
    assertThat(fun.longestValidParentheses(")()())")).isEqualTo(4);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void nestedParenthesis(P32LongestValidParenthesis fun) {
    assertThat(fun.longestValidParentheses("())((())")).isEqualTo(4);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void emptyString(P32LongestValidParenthesis fun) {
    assertThat(fun.longestValidParentheses("")).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void singleBracket(P32LongestValidParenthesis fun) {
    assertThat(fun.longestValidParentheses("(")).isEqualTo(0);
    assertThat(fun.longestValidParentheses(")")).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void startValid(P32LongestValidParenthesis fun) {
    assertThat(fun.longestValidParentheses("())")).isEqualTo(2);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void middleBreaks(P32LongestValidParenthesis fun) {
    assertThat(fun.longestValidParentheses(")())())")).isEqualTo(2);
    assertThat(fun.longestValidParentheses("()(()")).isEqualTo(2);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void entireValid(P32LongestValidParenthesis fun) {
    assertThat(fun.longestValidParentheses("(()())")).isEqualTo(6);
    assertThat(fun.longestValidParentheses("()(())")).isEqualTo(6);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void twoValidBrokenMiddleInvalidStartAndEnd(P32LongestValidParenthesis fun) {
    assertThat(fun.longestValidParentheses(")()())()()(")).isEqualTo(4);
  }
}
