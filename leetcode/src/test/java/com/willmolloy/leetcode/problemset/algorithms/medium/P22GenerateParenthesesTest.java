package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P22GenerateParenthesesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P22GenerateParenthesesTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P22GenerateParentheses.Java()),
        Arguments.of(new P22GenerateParenthesesScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void zero(P22GenerateParentheses fun) {
    assertThat(fun.generateParenthesis(0)).containsExactly("");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void one(P22GenerateParentheses fun) {
    assertThat(fun.generateParenthesis(1)).containsExactly("()");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void two(P22GenerateParentheses fun) {
    assertThat(fun.generateParenthesis(2)).containsExactly("(())", "()()");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void three(P22GenerateParentheses fun) {
    assertThat(fun.generateParenthesis(3))
        .containsExactly("((()))", "(()())", "(())()", "()(())", "()()()");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void four(P22GenerateParentheses fun) {
    assertThat(fun.generateParenthesis(4))
        .containsExactly(
            "(((())))",
            "((()()))",
            "((())())",
            "((()))()",
            "(()(()))",
            "(()()())",
            "(()())()",
            "(())(())",
            "(())()()",
            "()((()))",
            "()(()())",
            "()(())()",
            "()()(())",
            "()()()()");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void negative(P22GenerateParentheses fun) {
    assertThrows(IllegalArgumentException.class, () -> fun.generateParenthesis(-1));
  }
}
